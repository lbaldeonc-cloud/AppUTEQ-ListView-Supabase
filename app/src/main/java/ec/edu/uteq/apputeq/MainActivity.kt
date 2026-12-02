package ec.edu.uteq.apputeq

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import ec.edu.uteq.apputeq.ui.NoticiasFragment
import ec.edu.uteq.apputeq.ui.RevistasFragment
import ec.edu.uteq.apputeq.ui.VideosFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val navegacion = findViewById<BottomNavigationView>(R.id.navegacion)
        navegacion.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_noticias -> mostrar(NoticiasFragment())
                R.id.nav_videos -> mostrar(VideosFragment())
                R.id.nav_revistas -> mostrar(RevistasFragment())
            }
            true
        }
        if (savedInstanceState == null) {
            navegacion.selectedItemId = R.id.nav_noticias
        }
    }

    private fun mostrar(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.contenedor, fragment)
            .commit()
    }
}
