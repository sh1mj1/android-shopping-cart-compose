package nextstep.shoppingcart.study

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Dispatchers.Unconfined
import kotlinx.coroutines.launch
import kotlinx.coroutines.newFixedThreadPoolContext
import kotlinx.coroutines.runBlocking

@OptIn(DelicateCoroutinesApi::class)
val coroutineDispatcher = newFixedThreadPoolContext(1, "threads")


fun main() = runBlocking<Unit> {
    val job = launch {
        while (true) {
            println("While in ${Thread.currentThread().name}")
        }
    }

    job.cancel()
}

class StudyActivity : ComponentActivity() {
    val viewModel: StudyViewModel by lazy {
        StudyViewModel()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel.coroutineExample()
    }
}

class StudyViewModel : ViewModel() {
    fun coroutineExample() {
        viewModelScope.launch {
            val job = launch {
                while (true) {
                    println("While in ${Thread.currentThread().name}")
                }
            }
            job.cancel()
        }
    }
}