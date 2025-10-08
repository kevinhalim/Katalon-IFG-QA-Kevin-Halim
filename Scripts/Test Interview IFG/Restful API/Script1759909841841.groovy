import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webservice.verification.WSResponseManager
import groovy.json.JsonSlurper

// === BAGIAN PRODUCER: Membuat data baru melalui API ===

// 1. Definisikan data yang akan dibuat
String nameToCreate = "Kevin"
String jobToCreate = "QA Engineer"

// 2. Kirim request POST untuk membuat user baru
// Request object 'API/CreateUser' diambil dari Object Repository
def responseCreate = WS.sendRequest(findTestObject('API/CreateUser', [('userName') : nameToCreate, ('userJob') : jobToCreate]))

// 3. Verifikasi bahwa user berhasil dibuat (status code 201 Created)
WS.verifyResponseStatusCode(responseCreate, 201)

// 4. Ambil ID dari user yang baru saja dibuat dari response body
JsonSlurper slurper = new JsonSlurper()
Map parsedResponse = slurper.parseText(responseCreate.getResponseText())
String newUserId = parsedResponse.id.toString()

println("User berhasil dibuat dengan ID: " + newUserId)


// === BAGIAN CONSUMER: Mengambil dan memvalidasi data ===

// 5. Kirim request GET untuk mengambil data user berdasarkan ID yang didapat
def responseGet = WS.sendRequest(findTestObject('API/GetUser', [('userId') : newUserId]))

// 6. Verifikasi bahwa data user berhasil diambil (status code 200 OK)
WS.verifyResponseStatusCode(responseGet, 200)

// 7. Verifikasi konten respons, pastikan data yang diambil sesuai dengan yang dibuat
WS.verifyElementPropertyValue(responseGet, 'data.id', newUserId.toInteger())
WS.verifyElementPropertyValue(responseGet, 'data.first_name', nameToCreate) // reqres.in memetakan 'name' ke 'first_name'

println("Data user berhasil diambil dan diverifikasi.")