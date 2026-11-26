/*
 * Copyright (c) 2018. Jahir Fiquitiva
 *
 * Licensed under the CreativeCommons Attribution-ShareAlike
 * 4.0 International License. You may not use this file except in compliance
 * with the License. You may obtain a copy of the License at
 *
 *    http://creativecommons.org/licenses/by-sa/4.0/legalcode
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package dev.jahir.chipview.app

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import dev.jahir.chipview.ChipView

class MainActivity : AppCompatActivity() {
    
    private val chip: ChipView? by lazy {
        findViewById<ChipView?>(R.id.chip)
    }
    
    private val iconChip: ChipView? by lazy {
        findViewById<ChipView?>(R.id.icon_chip)
    }
    
    private val actionChip: ChipView? by lazy {
        findViewById<ChipView?>(R.id.action_chip)
    }
    
    private val strokeChip: ChipView? by lazy {
        findViewById<ChipView?>(R.id.stroke_chip)
    }
    
    private val fabChip: ChipView? by lazy {
        findViewById<ChipView?>(R.id.fab_chip)
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        // The toolbar is always dark, so the status bar icons have to stay light
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT))
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        applySystemBarsInsets(toolbar, findViewById(R.id.chips))
        
        chip?.setOnClickListener { showToast("You pressed the basic chip") }
        
        iconChip?.setOnClickListener { showToast("You pressed the chip with icon") }
        
        actionChip?.setOnClickListener { showToast("You pressed the chip with action icon") }
        actionChip?.setOnActionClickListener { showToast("You pressed the action icon") }
        
        strokeChip?.setOnClickListener { showToast("You pressed the stroked chip") }
        
        fabChip?.setOnClickListener { showToast("Am I even a FAB?") }
        fabChip?.setBackgroundResource(R.drawable.gradient)
    }
    
    /**
     * Pads the toolbar below the status bar and the chips above the navigation bar, because
     * edge-to-edge draws the layout behind both
     * @param toolbar the view that receives the status bar inset
     * @param chips the view that receives the navigation bar and side insets
     */
    private fun applySystemBarsInsets(toolbar: View, chips: View) {
        val chipsPadding = chips.paddingBottom
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root)) { _, windowInsets ->
            val insets = windowInsets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            toolbar.setPadding(insets.left, insets.top, insets.right, 0)
            chips.setPadding(
                chipsPadding + insets.left, chipsPadding,
                chipsPadding + insets.right, chipsPadding + insets.bottom)
            WindowInsetsCompat.CONSUMED
        }
    }
    
    private fun showToast(text: String) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show()
    }
}