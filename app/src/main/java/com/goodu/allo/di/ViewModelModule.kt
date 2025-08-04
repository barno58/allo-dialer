package com.goodu.allo.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.goodu.allo.features.call.incoming.IncomingCallViewModel
import com.goodu.allo.features.call.outgoing.OutgoingCallViewModel
import com.goodu.allo.features.contacts.ContactsViewModel
import com.goodu.allo.features.contacts.details.ContactDetailsViewModel
import com.goodu.allo.features.contacts.edit.EditContactViewModel
import com.goodu.allo.features.keypad.KeypadViewModel
import com.goodu.allo.features.recents.RecentsViewModel
import com.goodu.allo.features.settings.SettingsViewModel
import com.goodu.allo.features.settings.language.LanguageViewModel
import com.goodu.allo.features.settings.theme.ThemeViewModel
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.multibindings.IntoMap
import javax.inject.Provider

@Module
@InstallIn(ViewModelComponent::class)
abstract class ViewModelModule {

    @Binds
    abstract fun bindViewModelFactory(factory: ViewModelFactory): ViewModelProvider.Factory

    @Binds
    @IntoMap
    @ViewModelKey(ContactsViewModel::class)
    abstract fun bindContactsViewModel(viewModel: ContactsViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ContactDetailsViewModel::class)
    abstract fun bindContactDetailsViewModel(viewModel: ContactDetailsViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(EditContactViewModel::class)
    abstract fun bindEditContactViewModel(viewModel: EditContactViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(RecentsViewModel::class)
    abstract fun bindRecentsViewModel(viewModel: RecentsViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(KeypadViewModel::class)
    abstract fun bindKeypadViewModel(viewModel: KeypadViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(IncomingCallViewModel::class)
    abstract fun bindIncomingCallViewModel(viewModel: IncomingCallViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(OutgoingCallViewModel::class)
    abstract fun bindOutgoingCallViewModel(viewModel: OutgoingCallViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(SettingsViewModel::class)
    abstract fun bindSettingsViewModel(viewModel: SettingsViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(LanguageViewModel::class)
    abstract fun bindLanguageViewModel(viewModel: LanguageViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ThemeViewModel::class)
    abstract fun bindThemeViewModel(viewModel: ThemeViewModel): ViewModel
}

// ViewModelFactory.kt
class ViewModelFactory @Inject constructor(
    private val viewModels: MutableMap<Class<out ViewModel>, Provider<ViewModel>>
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val creator = viewModels[modelClass]
            ?: throw IllegalArgumentException("Unknown ViewModel class $modelClass")
        return creator.get() as T
    }
}

// ViewModelKey.kt
@MustBeDocumented
@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
@MapKey
annotation class ViewModelKey(val value: KClass<out ViewModel>)