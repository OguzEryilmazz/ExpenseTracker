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

    val allSaves : LiveData<List<Saves>> =savesDao.getAllSaves()

    fun insertSave(save: Saves) {
        viewModelScope.launch(Dispatchers.IO) {
            savesDao.insertSaves(save)
        }
    }
    fun deleteSave (save: Saves){
        viewModelScope.launch(Dispatchers.IO) {
            savesDao.deleteSaves(save)
        }
    }
}
