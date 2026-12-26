package com.example.firebase14.view

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.firebase14.R
import com.example.firebase14.modeldata.Siswa
import com.example.firebase14.view.route.DestinasiDetail
import com.example.firebase14.viewmodel.DetailViewModel
import com.example.firebase14.viewmodel.PenyediaViewModel
import com.example.firebase14.viewmodel.StatusDetailSiswa
import com.example.firebase14.viewmodel.StatusSimpan

@Composable
fun DetailSiswaScreen(
    navigateBack: () -> Unit,
    navigateToEdit: (Long) -> Unit,
    viewModel: DetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val statusHapus = viewModel.statusHapus
    val sibuk = statusHapus == StatusSimpan.Menyimpan
    val statusDetail = viewModel.statusDetail
    var konfirmasi by rememberSaveable { mutableStateOf(false) }

    LifecycleResumeEffect(viewModel) {
        viewModel.loadSiswa()
        onPauseOrDispose { }
    }
    BackHandler(enabled = sibuk) { }
    LaunchedEffect(statusHapus) {
        if (statusHapus == StatusSimpan.Berhasil) navigateBack()
    }

    Scaffold(
        topBar = { SiswaTopAppBar(stringResource(DestinasiDetail.titleRes), navigateBack, !sibuk) },
        floatingActionButton = {
            if (statusDetail is StatusDetailSiswa.Siap) {
                FloatingActionButton(
                    onClick = { if (!sibuk) navigateToEdit(statusDetail.siswa.id) },
                    modifier = Modifier.padding(dimensionResource(R.dimen.padding_large)),
                    shape = MaterialTheme.shapes.medium
                ) { Icon(painterResource(R.drawable.ic_edit), stringResource(R.string.update)) }
            }
        }
    ) { padding ->
        val bodyModifier = Modifier.padding(padding).fillMaxSize()
        when (statusDetail) {
            StatusDetailSiswa.Memuat -> LoadingScreen(bodyModifier)
            StatusDetailSiswa.Gagal -> ErrorScreen(viewModel::loadSiswa, bodyModifier)
            StatusDetailSiswa.TidakDitemukan -> PesanTengah(R.string.siswa_tidak_ditemukan, bodyModifier)
            is StatusDetailSiswa.Siap -> {
                Column(
                    bodyModifier.verticalScroll(rememberScrollState())
                        .padding(dimensionResource(R.dimen.padding_medium)),
                    verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium))
                ) {
                    DetailDataSiswa(statusDetail.siswa)
                    OutlinedButton(
                        onClick = { konfirmasi = true },
                        enabled = !sibuk,
                        shape = MaterialTheme.shapes.small,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            stringResource(if (sibuk) R.string.menghapus else R.string.delete),
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                    if (statusHapus == StatusSimpan.Gagal) {
                        Text(stringResource(R.string.gagal_hapus), color = MaterialTheme.colorScheme.error)
                    }
                }
                if (konfirmasi) {
                    AlertDialog(
                        onDismissRequest = { konfirmasi = false },
                        title = { Text(stringResource(R.string.attention)) },
                        text = { Text(stringResource(R.string.tanya)) },
                        confirmButton = {
                            TextButton(onClick = {
                                konfirmasi = false
                                viewModel.hapusSiswa()
                            }) { Text(stringResource(R.string.yes)) }
                        },
                        dismissButton = {
                            TextButton(onClick = { konfirmasi = false }) {
                                Text(stringResource(R.string.no))
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun DetailDataSiswa(siswa: Siswa) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    ) {
        Column(
            Modifier.fillMaxWidth().padding(dimensionResource(R.dimen.padding_medium)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium))
        ) {
            BarisDetailData(R.string.nama1, siswa.nama)
            BarisDetailData(R.string.alamat1, siswa.alamat)
            BarisDetailData(R.string.telpon1, siswa.telpon)
        }
    }
}

@Composable
private fun BarisDetailData(label: Int, nilai: String) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = dimensionResource(R.dimen.padding_medium)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(stringResource(label))
        Text(nilai, modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold, textAlign = TextAlign.End)
    }
}
