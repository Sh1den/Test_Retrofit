package com.example.test_retrofit.ui.viewmodels

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test_retrofit.data.remote.Api
import com.example.test_retrofit.data.remote.dto.TestSource
import com.example.test_retrofit.data.repository.Repository
import com.example.test_retrofit.data.repository.RepositoryImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class PagingStatus {
    SUCCESS,
    LOADING,
    INITIALIZATION,
    END
}
data class PagingState(
    val listSource: List<TestSource> = listOf(),
    val pagingStatus: PagingStatus = PagingStatus.INITIALIZATION
)
@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: RepositoryImpl
) : ViewModel(){
    private val _pagingState = MutableStateFlow<PagingState>(PagingState())
    val pagingState = _pagingState.asStateFlow()
    private val page = 1
    private val limit = 20

    fun loadPage(){
        if(_pagingState.value.pagingStatus == PagingStatus.END || _pagingState.value.pagingStatus == PagingStatus.LOADING) return
        val flowPaging = repository.getPage(page,limit)
        viewModelScope.launch {
            flowPaging.collect {
                resource ->
                if(resource.listSource.size < limit){
                    _pagingState.update {
                        it.copy(
                            listSource = it.listSource+resource.listSource,
                            pagingStatus = PagingStatus.END
                        )
                    }
                }
                else{
                    _pagingState.update {
                        it.copy(
                            listSource = it.listSource+resource.listSource,
                            pagingStatus = PagingStatus.SUCCESS
                        )
                    }
                }
            }
        }
    }
}

