import androidx.lifecycle.ViewModel
class LoginViewModel : ViewModel() {
    var email: String = ""
    var password: String = ""
    fun isValid(): Boolean = email.contains("@") && password.length >= 8
}
