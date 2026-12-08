import androidx.lifecycle.ViewModel
class MainViewModel : ViewModel() {
    private val _count = androidx.lifecycle.MutableLiveData(0)
    val count: androidx.lifecycle.LiveData<Int> = _count
    fun increment() { _count.value = (_count.value ?: 0) + 1 }
}
