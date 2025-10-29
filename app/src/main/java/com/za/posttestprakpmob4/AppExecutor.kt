package com.za.posttestprakpmob4

import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class AppExecutor {
    val diskIO: ExecutorService = Executors.newSingleThreadExecutor()
}
