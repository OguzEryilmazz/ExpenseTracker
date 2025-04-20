import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.expensetracker.data.entity.Saves
import com.example.expensetracker.room.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SavesViewModel(application: Application) : AndroidViewModel(application) {
    private val savesDao = AppDatabase.invoke(application).savesDao()

    val totalSaves: LiveData<Int> = savesDao.getTotalSaves()

    fun insertSave(save: Saves) {
        viewModelScope.launch(Dispatchers.IO) {
            savesDao.insertSaves(save)
        }
    }
}
