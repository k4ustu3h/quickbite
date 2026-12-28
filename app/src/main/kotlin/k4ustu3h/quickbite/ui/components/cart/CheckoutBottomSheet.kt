package k4ustu3h.quickbite.ui.components.cart

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldLabelPosition
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import k4ustu3h.quickbite.data.model.PaymentMethod
import k4ustu3h.quickbite.util.formatAsRupees

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutBottomSheet(
    restaurantName: String,
    initialAddress: String,
    initialPaymentMethod: PaymentMethod,
    itemCount: Int,
    grandTotalPaise: Int,
    onDismiss: () -> Unit,
    onConfirmOrder: (deliveryAddress: String, paymentMethod: PaymentMethod) -> Unit,
    modifier: Modifier = Modifier,
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        modifier = modifier,
    ) {
        val textFieldState = rememberTextFieldState(initialAddress)
        var selectedPayment by rememberSaveable { mutableStateOf(initialPaymentMethod) }

        val focusManager = LocalFocusManager.current
        val isAddressError = textFieldState.text.isBlank()

        Column(
            Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
                .padding(horizontal = 20.dp),
            Arrangement.spacedBy(16.dp),
        ) {
            Column(Modifier.fillMaxWidth(), Arrangement.spacedBy(8.dp)) {
                Text(
                    "Checkout",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleLarge,
                )
                Text(
                    "$restaurantName · $itemCount item(s)",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }

            Column(Modifier.fillMaxWidth(), Arrangement.spacedBy(8.dp)) {
                Text(
                    "Delivery Address",
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.titleSmall,
                )

                OutlinedTextField(
                    state = textFieldState,
                    modifier = Modifier.fillMaxWidth(),
                    isError = isAddressError,
                    labelPosition = TextFieldLabelPosition.Inside(),
                    placeholder = { Text("House no., street, landmark") },
                    supportingText = if (isAddressError) {
                        { Text("Enter a delivery address to continue") }
                    } else {
                        null
                    },
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Words,
                        imeAction = ImeAction.Done,
                    ),
                    onKeyboardAction = { focusManager.clearFocus() },
                    lineLimits = TextFieldLineLimits.MultiLine(maxHeightInLines = 2),
                    shape = OutlinedTextFieldDefaults.roundedShape,
                )
            }
            Column(Modifier.fillMaxWidth(), Arrangement.spacedBy(8.dp)) {
                PaymentMethod.entries.forEach { method ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .selectable(
                                selected = selectedPayment == method,
                                onClick = { selectedPayment = method },
                                role = Role.RadioButton,
                            )
                            .padding(4.dp, 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        RadioButton(
                            selectedPayment == method,
                            null,
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            method.label,
                            style = MaterialTheme.typography.bodyLarge,
                        )
                    }
                }
            }
            Button(
                { onConfirmOrder(textFieldState.text.toString().trim(), selectedPayment) },
                ButtonDefaults.shapes(),
                Modifier.fillMaxWidth(),
                !isAddressError,
            ) { Text("Confirm Order · ${grandTotalPaise.formatAsRupees()}") }
        }
    }
}
