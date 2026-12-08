package com.freetime.ssmpc.ui.screens

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.freetime.browser.BrowserMode
import com.freetime.browser.BrowserOptions
import com.freetime.browser.FreetimeBrowser
import com.freetime.donations.DonationTarget
import com.freetime.ssmpc.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DonateScreen(onBack: () -> Unit) {
    val context = LocalContext.current

    fun openTarget(target: DonationTarget.Link) =
        openDonationLink(context, target.url, target.label)

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.donate_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription =
                                stringResource(R.string.back_nav_desc),
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier =
                Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                DonationInfoCard(
                    title = stringResource(R.string.support_development),
                    text = stringResource(R.string.select_option_msg),
                    primary = true,
                )
            }

            item {
                DonationInfoCard(
                    title = stringResource(R.string.about_developer_title),
                    text = stringResource(R.string.about_developer_text),
                )
            }

            item {
                DonationInfoCard(
                    title = stringResource(R.string.donation_mission_title),
                    text = stringResource(R.string.donation_mission_text),
                )
            }

            item {
                Text(
                    text = stringResource(R.string.cash_label),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                )
            }

            item {
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                context.getString(R.string.DonViaGHSponsors),
                                "https://github.com/sponsors/FreetimeMaker",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(stringResource(R.string.DonViaGHSponsors))
                }
            }

            item {
                Text(
                    text = stringResource(R.string.crypto_label),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                )
            }

            item {
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                context.getString(R.string.nowpayments),
                                "https://nowpayments.io/donation/SuperSMP",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(stringResource(R.string.nowpayments))
                }
            }

            item {
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                context.getString(R.string.DonViaOxaPay),
                                "https://pay.oxapay.com/13038067",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(stringResource(R.string.DonViaOxaPay))
                }
            }

            item {
                val label = stringResource(R.string.DonViaBTC)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/60misly",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                val label = stringResource(R.string.DonViaETH)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/86fremd",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                val label = stringResource(R.string.DonViaUSDT)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/19tacit",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                val label = stringResource(R.string.DonViaUSDC)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/15snog",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                val label = stringResource(R.string.DonViaSHIB)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/18spile",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                val label = stringResource(R.string.DonViaDOGE)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/30allie",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                val label = stringResource(R.string.DonateViaTRON)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/15gown",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                val label = stringResource(R.string.DonViaLTC)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/77pudgy",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                val label = stringResource(R.string.DonViaBNB)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/02hanch",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                val label = stringResource(R.string.DonViaPEPE)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/73enow",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                val label = stringResource(R.string.DonViaSOL)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/54fled",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                val label = stringResource(R.string.DonViaDAI)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/27thio",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                val label = stringResource(R.string.DonViaTON)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/22frisk",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                val label = stringResource(R.string.DonViaPOL)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/23patas",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                val label = stringResource(R.string.DonViaOptimism)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/77salvy",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                val label = stringResource(R.string.DonViaARB)
                Button(
                    onClick = {
                        openTarget(
                            DonationTarget.Link(
                                label,
                                "https://nc-wallet.com/pay/80arui",
                            ),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(label)
                }
            }

            item {
                Button(
                    onClick = {
                        context.startActivity(
                            Intent(context, WalletAddressActivity::class.java),
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(stringResource(R.string.show_wallet_addresses))
                }
            }
        }
    }
}

@Composable
private fun DonationInfoCard(
    title: String,
    text: String,
    primary: Boolean = false,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors =
            CardDefaults.cardColors(
                containerColor =
                    if (primary) MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surfaceContainerHighest,
            ),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style =
                    if (primary) MaterialTheme.typography.titleLarge
                    else MaterialTheme.typography.titleMedium,
                color =
                    if (primary) MaterialTheme.colorScheme.onPrimaryContainer
                    else MaterialTheme.colorScheme.primary,
            )
            Spacer(Modifier.height(if (primary) 8.dp else 4.dp))
            Text(
                text = text,
                style =
                    if (primary) MaterialTheme.typography.bodyMedium
                    else MaterialTheme.typography.bodySmall,
                color =
                    if (primary) MaterialTheme.colorScheme.onPrimaryContainer
                    else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

private fun openDonationLink(context: Context, url: String, title: String) {
    val preferences =
        context.getSharedPreferences("ssmpc_prefs", Context.MODE_PRIVATE)
    val openExternalBrowser =
        preferences.getBoolean("open_external_browser", false)

    FreetimeBrowser.open(
        context = context,
        url = url,
        options =
            BrowserOptions(
                mode =
                    if (openExternalBrowser) BrowserMode.EXTERNAL
                    else BrowserMode.IN_APP,
                allowExternalFallback = true,
            ),
        openInApp =
            if (openExternalBrowser) null
            else
                { requestedUrl ->
                    context.startActivity(
                        Intent(context, DonateWebViewActivity::class.java)
                            .apply {
                                putExtra("url", requestedUrl)
                                putExtra("title", title)
                            },
                    )
                    true
                },
    )
}
