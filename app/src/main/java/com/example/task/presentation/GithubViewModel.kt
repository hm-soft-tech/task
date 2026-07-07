package com.example.task.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.task.data.dto.Item
import com.example.task.domain.GithubUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GithubViewModel @Inject constructor(
  private val githubUseCase: GithubUseCase

)   : ViewModel() {

  val _githubflow = MutableStateFlow(GithubUIState())
  private val  githubflow :  StateFlow<GithubUIState> = _githubflow


    fun getdatafromgithub(queryText: String){


        _githubflow.update {
            it.copy(
                isloading = true,
                errormessage = null,

            )
        }

        try {


            viewModelScope.launch {

                val data_list = githubUseCase(queryText)

                _githubflow.update {
                    it.copy(
                        isloading = false,
                        data = data_list
                    )
                }


            }
        }
        catch (e: Exception)
        {
            _githubflow.update {
                it.copy(
                  errormessage = e.message ?: "some error occur"
                )
            }


        }




    }







}

data class GithubUIState(
  val isloading : Boolean =false,
  val errormessage: String? =null,
  val data : List<Item> = emptyList()

)