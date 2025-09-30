package io.ashkay.learnandroid.viewmodel


interface AshViewModel {
    fun onCleared()
}

open class AshViewModelImpl: AshViewModel {
    var counter = 0

    override fun onCleared() {
    }
}

class AshViewModelStore {
    private val map = mutableMapOf<String, AshViewModel>()

    fun put(key: String, viewModel: AshViewModel) {
        map[key] = viewModel
    }

    fun get(key: String): AshViewModel? = map[key]

    fun clear() {
        for (vm in map.values) {
            vm.onCleared()
        }
        map.clear()
    }
}

class AshViewModelProvider(
    private val store: AshViewModelStore,
    private val factory: () -> AshViewModel
) {
    fun <T : AshViewModel> get(key: String): T {
        val existing = store.get(key)
        if (existing != null) {
            @Suppress("UNCHECKED_CAST")
            return existing as T
        }
        val newVm = factory()
        store.put(key, newVm)
        @Suppress("UNCHECKED_CAST")
        return newVm as T
    }
}