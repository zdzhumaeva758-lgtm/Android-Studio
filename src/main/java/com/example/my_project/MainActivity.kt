package com.example.My_project

import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.My_project.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Стартуем с Земли
        showPlanet(Planet.EARTH)
        setupListeners()

        // Ставим иконку по текущей теме:
        // ночь -> солнце (нажми — будет светло), день -> луна
        binding.btnTheme.setImageResource(currentThemeIcon())
    }

    private fun currentThemeIcon(): Int {
        val isNight = (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                Configuration.UI_MODE_NIGHT_YES
        return if (isNight) R.drawable.ic_sun else R.drawable.ic_night
    }

    private fun setupListeners() {
        // Переход на экран автора
        binding.btnAuthor.setOnClickListener {
            startActivity(Intent(this, AuthorActivity::class.java))
        }

        // Смена темы (светлая/тёмная)
        binding.btnTheme.setOnClickListener {
            val isNight = (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                    Configuration.UI_MODE_NIGHT_YES
            AppCompatDelegate.setDefaultNightMode(
                if (isNight) AppCompatDelegate.MODE_NIGHT_NO else AppCompatDelegate.MODE_NIGHT_YES
            )
            // Активность пересоздастся автоматически,
            // иконка обновится в onCreate — ничего больше делать не нужно
        }

        // Кнопки выбора планет
        binding.btnMercury.setOnClickListener { showPlanet(Planet.MERCURY) }
        binding.btnVenus.setOnClickListener   { showPlanet(Planet.VENUS) }
        binding.btnEarth.setOnClickListener   { showPlanet(Planet.EARTH) }
        binding.btnMars.setOnClickListener    { showPlanet(Planet.MARS) }
        binding.btnJupiter.setOnClickListener { showPlanet(Planet.JUPITER) }
        binding.btnSaturn.setOnClickListener  { showPlanet(Planet.SATURN) }
        binding.btnUranus.setOnClickListener  { showPlanet(Planet.URANUS) }
        binding.btnNeptune.setOnClickListener { showPlanet(Planet.NEPTUNE) }
    }

    private fun showPlanet(planet: Planet) {
        // 1. Смена иконки
        binding.ivPlanet.setImageResource(planet.iconRes)
        // 2. Обновление факта
        binding.tvFact.text = getString(planet.factRes)
        // 3. Обновление статуса "Выбрана: X"
        binding.tvStatus.text = getString(R.string.status_selected, getString(planet.nameRes))
        // 4. Перекраска статус-бара
        @Suppress("DEPRECATION")
        window.statusBarColor = getColor(planet.colorRes)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}

// enum, объединяющий все ресурсы планеты
enum class Planet(
    val nameRes: Int,
    val factRes: Int,
    val iconRes: Int,
    val colorRes: Int
) {
    URANUS(R.string.planet_uranus, R.string.fact_uranus, R.drawable.ic_uranus, R.color.planet_uranus),
    NEPTUNE(R.string.planet_neptune, R.string.fact_neptune, R.drawable.ic_neptune, R.color.planet_neptune),
    MERCURY(R.string.planet_mercury, R.string.fact_mercury, R.drawable.ic_mercury, R.color.planet_mercury),
    VENUS(R.string.planet_venus, R.string.fact_venus, R.drawable.ic_venus, R.color.planet_venus),
    EARTH(R.string.planet_earth, R.string.fact_earth, R.drawable.ic_earth, R.color.planet_earth),
    MARS(R.string.planet_mars, R.string.fact_mars, R.drawable.ic_mars, R.color.planet_mars),
    JUPITER(R.string.planet_jupiter, R.string.fact_jupiter, R.drawable.ic_jupiter, R.color.planet_jupiter),
    SATURN(R.string.planet_saturn, R.string.fact_saturn, R.drawable.ic_saturn, R.color.planet_saturn)
}
