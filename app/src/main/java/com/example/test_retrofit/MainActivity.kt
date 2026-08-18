package com.example.test_retrofit

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.test_retrofit.data.remote.Api
import com.example.test_retrofit.data.remote.dto.TestSource
import com.example.test_retrofit.ui.theme.Test_RetrofitTheme
import com.example.test_retrofit.ui.viewmodels.MainViewModel
import com.example.test_retrofit.ui.viewmodels.PagingStatus
import dagger.hilt.android.AndroidEntryPoint
import java.nio.file.WatchEvent

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Test_RetrofitTheme {
                Scaffold() {
                    val mainViewModel: MainViewModel = hiltViewModel()
                    val statePaging by mainViewModel.pagingState.collectAsStateWithLifecycle()
                    if(statePaging.pagingStatus == PagingStatus.INITIALIZATION){
                        Box(
                            modifier = Modifier.padding(it).fillMaxSize()
                        ){
                            CircularProgressIndicator()
                        }
                    }
                    else{
                        LazyColumn(
                            modifier = Modifier.padding(it).fillMaxSize()
                        ) {
                            items(
                                items = statePaging.listSource,
                                key = {}
                            )
                        }
                    }
                }
            }
        }
    }
}
@Composable
fun CastomCard(
    testSource: TestSource
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxHeight(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(testSource.name)
            Spacer(modifier = Modifier.size(40.dp))
            Text(testSource.crateAt)
        }
    }
    Spacer(Modifier.size(10.dp))
}
