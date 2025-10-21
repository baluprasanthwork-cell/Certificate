import com.kms.katalon.core.annotation.Keyword

class DataUtils {

	@Keyword
	def generateRandomEmail() {
		String random = UUID.randomUUID().toString().substring(0,8)
		return "user_${random}@example.com"
	}
}