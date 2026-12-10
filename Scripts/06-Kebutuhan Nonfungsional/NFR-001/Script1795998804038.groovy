import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.util.KeywordUtil

List results = (List) new groovy.lang.GroovyShell().evaluate('''
import java.net.CookieManager
import java.net.URI
import java.net.URLEncoder
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.time.Duration
import java.util.concurrent.Callable
import java.util.concurrent.CountDownLatch
import java.util.concurrent.Executors
import java.util.concurrent.Future
import java.util.regex.Pattern

String baseUrl = "https://simk-rsfatima.web.id"

List<String> akunList = [
	"00735", 
	"00625",
	"00985",
	"00911",
	"00938",
	"00764",
	"00905",
	"00648",
	"01149",
	"00844"
]

def pool = Executors.newFixedThreadPool(10)
def startGate = new CountDownLatch(1)
Pattern csrfInput = Pattern.compile(/name=["']_token["'][^>]*value=["']([^"']+)["']/)
Pattern csrfMeta  = Pattern.compile(/name=["']csrf-token["'][^>]*content=["']([^"']+)["']/)

List<Future> futures = []

for (String nipItem : akunList) {
	final String nip = nipItem 
	Callable task = new Callable() {
		Map call() {
			CookieManager cm = new CookieManager()
			HttpClient client = HttpClient.newBuilder()
				.cookieHandler(cm)
				.followRedirects(HttpClient.Redirect.NORMAL)
				.connectTimeout(Duration.ofSeconds(10))
				.build()

			startGate.await()

			long t0 = System.currentTimeMillis()
			try {
				HttpRequest reqGet = HttpRequest.newBuilder(URI.create(baseUrl + "/login"))
					.timeout(Duration.ofSeconds(15)).GET().build()
				HttpResponse<String> resGet = client.send(reqGet, HttpResponse.BodyHandlers.ofString())
				String body = resGet.body() ?: ""
				def m1 = csrfInput.matcher(body)
				def m2 = csrfMeta.matcher(body)
				String token = m1.find() ? m1.group(1) : (m2.find() ? m2.group(1) : "")
				if (!token) {
					return [nip: nip, ok: false, status: resGet.statusCode(), dashMs: 0L, ms: System.currentTimeMillis() - t0, err: "CSRF token tidak ditemukan"]
				}

				String form = "_token=" + URLEncoder.encode(token, "UTF-8") +
							  "&login=" + URLEncoder.encode(nip, "UTF-8") +
							  "&password=" + URLEncoder.encode(nip, "UTF-8")
				HttpRequest reqPost = HttpRequest.newBuilder(URI.create(baseUrl + "/login"))
					.timeout(Duration.ofSeconds(15))
					.header("Content-Type", "application/x-www-form-urlencoded")
					.POST(HttpRequest.BodyPublishers.ofString(form))
					.build()
				HttpResponse<String> resDash = client.send(reqPost, HttpResponse.BodyHandlers.ofString())

				long tDash0 = System.currentTimeMillis()
				HttpRequest reqReload = HttpRequest.newBuilder(resDash.uri())
					.timeout(Duration.ofSeconds(15)).GET().build()
				HttpResponse<String> resReload = client.send(reqReload, HttpResponse.BodyHandlers.ofString())
				long dashMs = System.currentTimeMillis() - tDash0
				long totalMs = System.currentTimeMillis() - t0

				boolean ok = (resReload.statusCode() == 200) && !resReload.uri().toString().contains("/login")
				return [nip: nip, ok: ok, status: resReload.statusCode(), dashMs: dashMs, ms: totalMs, err: ok ? "" : "Redirect ke " + resReload.uri()]
			} catch (Exception e) {
				return [nip: nip, ok: false, status: 0, dashMs: 0L, ms: System.currentTimeMillis() - t0, err: e.toString()]
			}
		}
	}
	futures.add(pool.submit(task))
}

startGate.countDown()

List out = []
for (Future f : futures) {
	out.add(f.get())
}
pool.shutdown()
return out
''')

long maxDashMs = 0L
long sumDashMs = 0L
int gagal = 0

for (int i = 0; i < results.size(); i++) {
	Map r = results[i]
	long dMs = (r.dashMs ?: 0L) as long
	long totMs = (r.ms ?: 0L) as long
	KeywordUtil.logInfo("User #${i + 1} (${r.nip}) | HTTP ${r.status} | Muat Dashboard: ${dMs} ms | Total: ${totMs} ms | OK: ${r.ok} ${r.err}")
	if (!r.ok) gagal++
	if (dMs > maxDashMs) maxDashMs = dMs
	sumDashMs += dMs
}

long avgDashMs = Math.round(sumDashMs / (double) results.size())
KeywordUtil.logInfo("RINGKASAN NFR-001 (10 Pengguna Bersamaan)")
KeywordUtil.logInfo("Gagal: ${gagal}/10 | Rata-rata Muat Halaman: ${avgDashMs} ms | Maksimal: ${maxDashMs} ms (Batas: <= 5000 ms)")

if (gagal == 0 && maxDashMs <= 5000L) {
	KeywordUtil.markPassed("NFR-001 LULUS: 10 pengguna bersamaan sukses (0 error), rata-rata ${avgDashMs} ms, maksimal ${maxDashMs} ms (<= 5000 ms).")
} else {
	KeywordUtil.markFailed("NFR-001 GAGAL: ${gagal} error, maksimal waktu muat ${maxDashMs} ms.")
}
