package mfs.tech.todo

import android.os.Bundle
import mfs.tech.todo.common.BaseActivity
import mfs.tech.todo.common.viewbinding.viewBinding
import mfs.tech.todo.databinding.ActivityMainBinding
import mfs.tech.todo.list.ListFragment

class MainActivity : BaseActivity() {

    override val layoutResource: Int = R.layout.activity_main
    private val binding: ActivityMainBinding by viewBinding()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding.container

        supportFragmentManager.beginTransaction()
            .replace(binding.container.id, ListFragment.newInstance())
            .addToBackStack(null)
            .commit()
    }
}