package X;

import android.app.AlertDialog;
import android.content.Context;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MVz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4600MVz {
    public static AlertDialog A00;
    public static AlertDialog A01;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3 A[PHI: r4
      0x00a3: PHI (r4v11 int) = (r4v2 int), (r4v4 int), (r4v12 int) binds: [B:64:0x00ff, B:61:0x00f4, B:39:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f0 A[PHI: r4
      0x00f0: PHI (r4v8 int) = (r4v5 int), (r4v12 int) binds: [B:59:0x00ed, B:39:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x00fb A[PHI: r4
      0x00fb: PHI (r4v7 int) = (r4v3 int), (r4v12 int) binds: [B:62:0x00f8, B:39:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x010a A[PHI: r4
      0x010a: PHI (r4v6 int) = (r4v0 int), (r4v12 int) binds: [B:66:0x0107, B:39:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x009a. Please report as an issue. */
    public static /* synthetic */ void A00(Context context, View view, TaskViewModel taskViewModel, InterfaceC6695NRp interfaceC6695NRp, String str, Function0 function0, Function1 function1, int i) throws 0Up {
        AlertDialog alertDialogA00;
        int i2;
        int i3;
        Function0 function0A01 = function0;
        if ((i & 32) != 0) {
            function0A01 = C1655L8w.A01(49);
        }
        if ((i & 64) != 0) {
            function1 = C6607NOe.A02(50);
        }
        csz.A0q(interfaceC6695NRp, 0);
        csz.A0f(taskViewModel);
        csz.A0i(function0A01);
        csz.A0j(function1);
        6wt r2 = AbstractC1600L6t.A0r();
        MEJ.Default.A00();
        Number numberA10 = AbstractC1602L6v.A10(r2);
        if (interfaceC6695NRp instanceof N7H) {
            AlertDialog alertDialog = A01;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            A01 = null;
            return;
        }
        if (interfaceC6695NRp instanceof N7F) {
            AlertDialog alertDialog2 = A01;
            if (alertDialog2 != null) {
                alertDialog2.dismiss();
            }
            A01 = null;
            if (!str.equals("TaskManagementLauncher") || taskViewModel.A04.A0G) {
                return;
            }
            WlN wlNA01 = WlN.A01(view, 2132029863, 0);
            wlNA01.A0D(new ViewOnClickListenerC5437Mps(function1, interfaceC6695NRp, 7), ((XcF) wlNA01).A06.getText(2132029867));
            wlNA01.A06();
            return;
        }
        if (interfaceC6695NRp instanceof N7G) {
            AlertDialog alertDialog3 = A01;
            if (alertDialog3 != null) {
                alertDialog3.dismiss();
            }
            alertDialogA00 = null;
            A01 = null;
            AlertDialog alertDialog4 = A00;
            if (alertDialog4 != null) {
                alertDialog4.dismiss();
            }
            C5287MlS c5287MlS = ((N7G) interfaceC6695NRp).A00;
            Integer num = c5287MlS.A00;
            if (num != null) {
                int iIntValue = num.intValue();
                switch (iIntValue) {
                    case TonePalette.NEUTRAL /* 1 */:
                        i2 = 2132029833;
                        i3 = 2132029832;
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 4:
                        i2 = 2132029869;
                        switch (iIntValue) {
                            case TonePalette.NEUTRAL /* 1 */:
                                i3 = 2132029832;
                                break;
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                i3 = 2132029868;
                                break;
                            case 3:
                            case 6:
                            default:
                                i3 = 2132029821;
                                break;
                            case 4:
                                i3 = 2132029834;
                                break;
                            case 5:
                                i3 = 2132029836;
                                break;
                            case 7:
                                i3 = 2132029870;
                                break;
                        }
                        break;
                    case 3:
                        i2 = 2132029826;
                        i3 = 2132029821;
                        break;
                    case 5:
                        i2 = 2132029838;
                        i3 = 2132029836;
                        break;
                    case 6:
                        i2 = 2132029823;
                        i3 = 2132029821;
                        break;
                    case 7:
                        i2 = 2132029870;
                        i3 = 2132029870;
                        break;
                    default:
                        i2 = 2132029822;
                        switch (iIntValue) {
                            case TonePalette.NEUTRAL /* 1 */:
                                i3 = 2132029832;
                                break;
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                i3 = 2132029868;
                                break;
                            case 3:
                            case 6:
                            default:
                                i3 = 2132029821;
                                break;
                            case 4:
                                i3 = 2132029834;
                                break;
                            case 5:
                                i3 = 2132029836;
                                break;
                            case 7:
                                i3 = 2132029870;
                                break;
                        }
                        break;
                }
                AlertDialog.Builder builderA09 = AbstractC1603L6w.A09(context, numberA10);
                boolean z = false;
                int i4 = 2132029839;
                if (num == 0Rv.A0j) {
                    z = true;
                    i4 = 2132029837;
                }
                builderA09.setTitle(i2);
                String str2 = c5287MlS.A01;
                if (str2 == null || builderA09.setMessage(str2) == null) {
                    builderA09.setMessage(i3);
                }
                builderA09.setPositiveButton(i4, new DialogInterfaceOnClickListenerC5368MnE(2, function0A01, taskViewModel, c5287MlS, z));
                if (!z) {
                    builderA09.setNegativeButton(2132029835, DialogInterfaceOnClickListenerC5388MnY.A00);
                }
                alertDialogA00 = builderA09.create();
            }
            A00 = alertDialogA00;
            if (alertDialogA00 == null) {
                return;
            }
        } else {
            if (!(interfaceC6695NRp instanceof N7E)) {
                return;
            }
            AlertDialog alertDialog5 = A01;
            if (alertDialog5 != null) {
                alertDialog5.dismiss();
            }
            alertDialogA00 = AbstractC4545MTw.A00(context, ((N7E) interfaceC6695NRp).A00, true);
            A01 = alertDialogA00;
        }
        alertDialogA00.show();
    }
}
