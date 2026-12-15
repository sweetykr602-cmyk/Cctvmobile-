package com.cctv.hdmimonitor

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout

import com.jiangdg.ausbc.MultiCameraClient
import com.jiangdg.ausbc.base.CameraActivity
import com.jiangdg.ausbc.callback.ICameraStateCallBack
import com.jiangdg.ausbc.widget.AspectRatioTextureView
import com.jiangdg.ausbc.widget.IAspectRatio

class MainActivity : CameraActivity() {

    private lateinit var cameraContainer: FrameLayout

    override fun getRootView(layoutInflater: LayoutInflater): View {
        cameraContainer = FrameLayout(this)
        cameraContainer.setBackgroundColor(android.graphics.Color.BLACK)
        return cameraContainer
    }

    override fun getCameraView(): IAspectRatio {
        return AspectRatioTextureView(this)
    }

    override fun getCameraViewContainer(): ViewGroup {
        return cameraContainer
    }

    override fun onCameraState(
        self: MultiCameraClient.ICamera,
        code: ICameraStateCallBack.State,
        msg: String?
    ) {
        // Camera state callback
    }
}
