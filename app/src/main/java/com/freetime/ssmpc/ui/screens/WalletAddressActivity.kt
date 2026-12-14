package com.freetime.ssmpc.ui.screens

import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.freetime.ssmpc.R
import com.freetime.ssmpc.ui.theme.SuperSMPTheme

class WalletAddressActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        hideSystemBars()

        setContent {
            SuperSMPTheme {
                WalletAddressScreen(onBack = { finish() })
            }
        }
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            hideSystemBars()
        }
    }

    private fun hideSystemBars() {
        val windowInsetsController =
            WindowCompat.getInsetsController(window, window.decorView)
        windowInsetsController.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        windowInsetsController.hide(WindowInsetsCompat.Type.systemBars())
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WalletAddressScreen(onBack: () -> Unit) {
    val walletAddresses =
        listOf(
            walletNetworkLabel("BTC", "BTC") to
                "1DsCAVrzvGokrzXpe6YR33QuTo5EppiKRE",
            walletNetworkLabel("ETH", "ETH") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("USDT", "Tron") to
                "TKUNwoQMyLuJzUzWPKwA7yw4qujz2Pz6gS",
            walletNetworkLabel("USDT", "ETH") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("USDT", "Polygon") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("USDT", "BSC") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("USDT", "SOL") to
                "6K6gpBF9nyrSL2vzSaFDZgAJQurkoEzPGtK67WAg6FjX",
            walletNetworkLabel("USDT", "TON") to
                "UQANB5nn0Oinom7IFkbClwRWRpK2zfal6sO11988Y85AamDS",
            walletNetworkLabel("USDT", "Optimism") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("USDC", "ETH") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("USDC", "Polygon") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("USDC", "BSC") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("USDC", "SOL") to
                "6K6gpBF9nyrSL2vzSaFDZgAJQurkoEzPGtK67WAg6FjX",
            walletNetworkLabel("USDC", "Arbitrum") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("USDC", "Optimism") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("SHIB", "ETH") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("SHIB", "BSC") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("CTC", "Polygon") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("BNB", "BSC") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("SOL", "SOL") to
                "6K6gpBF9nyrSL2vzSaFDZgAJQurkoEzPGtK67WAg6FjX",
            walletNetworkLabel("ROX", "SOL") to
                "6K6gpBF9nyrSL2vzSaFDZgAJQurkoEzPGtK67WAg6FjX",
            walletNetworkLabel("ROX", "Polygon") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("ROX", "BSC") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("PEPE", "ETH") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("DAI", "BEP") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("DAI", "Polygon") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("DAI", "ETH") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("TRON", "Tron") to
                "TKUNwoQMyLuJzUzWPKwA7yw4qujz2Pz6gS",
            walletNetworkLabel("TRON", "BEP") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("LTC", "LTC") to
                "LU2ERRXKTeKnzpuieQcpsBteViEY7ff5Wg",
            walletNetworkLabel("Bitcoin Cash", "BCH") to
                "qz5klapp9c4kq97psu5rg7sq9quu3vcv7qan8dn6ts",
            walletNetworkLabel("DOGE", "DOGE") to
                "DFZtQ1SedQFGijrR7LJ55RFBNFVQpbGULn",
            walletNetworkLabel("DOGE", "BEP") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("TON", "TON") to
                "UQANB5nn0Oinom7IFkbClwRWRpK2zfal6sO11988Y85AamDS",
            walletNetworkLabel("DOGE", "BEP") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("POL", "Polygon") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("POL", "ETH") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("HSH", "BEP") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("ARB", "Arbitrum") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("Optimism", "Optimism") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            walletNetworkLabel("USDS", "ETH") to
                "0x3d3eee5b542975839d2dccbf2f97139debc711bc",
            stringResource(R.string.wallet_token_or_nft, "SOL") to
                "8xB5kxQMHr44czWYdNZTrwvho17SW23KEnAMxe7V85RR",
            stringResource(R.string.wallet_token_or_nft, "ETH") to
                "0xba8bBaE3168062699E668Be7d99AB10B790aB467",
            walletNetworkLabel("Monad", "ETH") to
                "0xba8bBaE3168062699E668Be7d99AB10B790aB467",
            stringResource(R.string.wallet_token_or_nft, "BASE") to
                "0xba8bBaE3168062699E668Be7d99AB10B790aB467",
            "SUI" to
                "0x366f1e1d6d404351cbf9836494206aab43264fd60228b15c06e275bd7b161b78",
            stringResource(R.string.wallet_token_or_nft, "POL") to
                "0xba8bBaE3168062699E668Be7d99AB10B790aB467",
            walletNetworkLabel("HYPE", "ETH") to
                "0xba8bBaE3168062699E668Be7d99AB10B790aB467",
            "XMR" to
                "49szz88CqMWGgyDxp7VqvBS62pGLQcV4YPSBHcLwtxAXLz1Wngf8vW6is4w13Au7C2RovrTiJQaGDV5VBhFnyMBsM44Pn2P",
            "DASH" to "Xhr4Nirm7AZVtSF8ovsy5nEeXhS8Tv24pV",
            "ZEC" to
                "u14l4cu9m4z8r92ut4j6fqz99wuttrq2u7gtlvgm84j3g7p32a74257c5882nd6emzdwkx97had5tfhaz0k7mr9urpp4nf9fq7wcj2txggl5ttxu8xnz8khxpnhuj24r29av00egp59jzxsule409apmul3uskny566hfkhz3lgfkxwavpjf37sf64jpdnht6sf759e09043je7z7kdje",
            "COSA" to "0xA2C0CF8a702475b12865E1C28C7319f9A6806B25",
            "Pirate Cash" to "0xA2C0CF8a702475b12865E1C28C7319f9A6806B25",
        )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.wallet_addresses_title))
                },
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
        Column(
            modifier =
                Modifier.padding(innerPadding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            walletAddresses.forEach { (name, address) ->
                WalletAddressCard(name, address)
            }
        }
    }
}

@Composable
private fun walletNetworkLabel(asset: String, network: String): String =
    stringResource(R.string.wallet_network_only, asset, network)

@Composable
fun WalletAddressCard(name: String, address: String) {
    val context = LocalContext.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors =
            CardDefaults.cardColors(
                containerColor =
                    MaterialTheme.colorScheme.surfaceContainerHighest,
            ),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = address,
                style =
                    MaterialTheme.typography.bodyMedium.copy(
                        fontFamily = FontFamily.Monospace,
                    ),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = {
                    val clipboard =
                        context.getSystemService(Context.CLIPBOARD_SERVICE)
                            as ClipboardManager
                    val clip =
                        android.content.ClipData.newPlainText(
                            context.getString(R.string.wallet_address_label),
                            address,
                        )
                    clipboard.setPrimaryClip(clip)
                    Toast.makeText(
                            context,
                            context.getString(R.string.address_copied),
                            Toast.LENGTH_SHORT,
                        )
                        .show()
                },
                modifier = Modifier.align(Alignment.End),
            ) {
                Icon(
                    Icons.Default.ContentCopy,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.copy_address))
            }
        }
    }
}
