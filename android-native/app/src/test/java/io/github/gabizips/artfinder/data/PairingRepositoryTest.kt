package io.github.gabizips.artfinder.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class PairingRepositoryTest {
    private val repository = PairingRepository()

    @Test
    fun acceptsPrivateLanPairingEndpoint() {
        assertEquals(
            "192.168.1.20",
            repository.validateEndpoint("http://192.168.1.20:43117/v1/pair/random-token").host,
        )
    }

    @Test
    fun rejectsPublicOrLoopbackEndpoints() {
        listOf(
            "http://8.8.8.8:43117/v1/pair/token",
            "http://127.0.0.1:43117/v1/pair/token",
            "https://192.168.1.20:43117/v1/pair/token",
            "http://192.168.1.20:43117/other/token",
            "http://user@192.168.1.20:43117/v1/pair/token",
        ).forEach { endpoint ->
            assertThrows(IllegalArgumentException::class.java) { repository.validateEndpoint(endpoint) }
        }
    }

    @Test
    fun acceptsAllRfc1918Ranges() {
        listOf("10.0.0.2", "172.16.0.2", "172.31.255.2", "192.168.50.2").forEach { host ->
            assertEquals(host, repository.validateEndpoint("http://$host:8080/v1/pair/token").host)
        }
    }

    @Test
    fun decryptsEnvelopeMatchingDesktopProtocol() {
        val envelope = """{"version":1,"algorithm":"AES-256-GCM","nonce":"AAECAwQFBgcICQoL","ciphertext":"PCCgfreWq3TjY626ncsLAvak5FHSQX09ShOj7HMNZcAhQtuP2-M-ugfBHJnh6EZLzGMbrzm3179Y-FhwfZDX1IROsx__80UTeTDPAJvmb4RLqPMWBBY2FdHf_a0Mld7iuZE8lYZ7szj4c0zXOwEDRcFFDsqBoEm4d90RovCDHXqZfiKy1bC4cTLDPMBRthO2RJGGRhc9sTnjKpoUn42dj_TkvC-S3bwX3wqr2OXbpN3yvK9R_4sa0Amqs7MDpMOafCKop3Cgq-UVNaGD3iS38IgflAUfOsHTJcTXhQ0a0LsTaovko3khH3Ah0XDBZA40hf3WAbBRpNZyCBUW_74__AlDUmsXY-NK_0sEUUlGtqA","expires_at":2000000000}"""
        val key = ByteArray(32) { it.toByte() }
        val imported = repository.decryptEnvelope(envelope, key)
        assertEquals("Forest", imported.categories?.single()?.label)
        assertEquals(listOf("forest illustration"), imported.categories?.single()?.sourceTags?.get("pixiv"))
        assertEquals("fixture-not-a-secret", imported.credentials["TUMBLR_API_KEY"])
    }
}
