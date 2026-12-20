package com.budget.money.feature.lock

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import com.budget.money.core.money.Currency
import com.budget.money.core.money.MoneyFormat
import com.budget.money.ui.AppUiState
import com.budget.money.ui.AppViewModel

/** Shows or hides wallet amounts on this device. */
@Suppress("UNUSED_PARAMETER")
@Composable
fun WalletBalanceVisibilityControl(
    vm: AppViewModel,
    state: AppUiState,
    onSetupPin: () -> Unit = {},
    showLabel: Boolean = false,
    tint: Color = MaterialTheme.colorScheme.primary,
) {
    val visible = state.walletBalancesVisible
    val description = if (visible) "Hide wallet balances" else "Show wallet balances"
    val actionLabel = if (visible) "Hide" else "Show"
    val action = {
        if (visible) vm.hideWalletBalances() else vm.revealWalletBalances()
    }
    val icon = if (visible) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility
    if (showLabel) {
        androidx.compose.material3.TextButton(
            onClick = action,
            modifier = Modifier.semantics { contentDescription = description },
        ) {
            Icon(icon, contentDescription = null, tint = tint)
            Text(actionLabel)
        }
    } else {
        IconButton(
            onClick = action,
            modifier = Modifier.semantics { contentDescription = description },
        ) {
            Icon(icon, contentDescription = null, tint = tint)
        }
    }
}

/** Keeps hidden amounts out of both visible text and accessibility semantics. */
@Composable
fun ProtectedBalanceValue(
    amountMinor: Long,
    currency: Currency,
    visible: Boolean,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.bodyMedium,
    color: Color = MaterialTheme.colorScheme.onSurface,
    maxLines: Int = Int.MAX_VALUE,
    amountLabel: String = "Balance",
) {
    val formatted = if (visible) MoneyFormat.format(amountMinor, currency) else null
    Text(
        text = formatted ?: "••••••",
        modifier = modifier.semantics {
            contentDescription = if (formatted == null) {
                "$amountLabel hidden"
            } else {
                "$amountLabel $formatted"
            }
        },
        style = style,
        color = color,
        maxLines = maxLines,
    )
}
