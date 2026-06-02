package com.example.pr10
import Draw2D
import SpaceView
import android.os.Bundle
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val spaceView = SpaceView(this)
        setContentView(spaceView)
        //val draw2D = Draw2D(this)
        //setContentView(draw2D)
    }
}