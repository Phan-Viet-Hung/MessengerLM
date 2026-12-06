package X;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.preference.TwoStatePreference;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MnE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DialogInterfaceOnClickListenerC5368MnE implements DialogInterface.OnClickListener {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public DialogInterfaceOnClickListenerC5368MnE(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = z;
        this.A00 = obj3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                TwoStatePreference twoStatePreference = (TwoStatePreference) this.A02;
                boolean z = this.A03;
                boolean z2 = !z;
                twoStatePreference.setChecked(z2);
                Xer xer = (Xer) this.A00;
                if (xer.A04 != null) {
                    String key = twoStatePreference.getKey();
                    String strA0D = xer.A04.A0D();
                    if (key != null ? key.equals(strA0D) : strA0D == null) {
                        Xer.A05(xer, z);
                    }
                }
                18n.A0E(xer.A09).putBoolean((1Dh) this.A01, z2).commit();
                dialogInterface.dismiss();
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Context context = (Context) this.A01;
                AbstractC4942MeC.A01(context);
                ((C5283MlA) this.A02).A03(this.A03 ? "login_no_username_error_dialog_sign_up_clicked" : "login_no_password_error_dialog_sign_up_clicked", "", 39C.A03("login_source", "Login"));
                C5090Mgp c5090Mgp = (C5090Mgp) this.A00;
                c5090Mgp.A03(context, "NATIVE_LOGIN_FORM", null, null, new C1664L9f(context, c5090Mgp, 124));
                break;
            default:
                AlertDialog alertDialog = AbstractC4600MVz.A00;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                }
                AbstractC4600MVz.A00 = null;
                if (!this.A03) {
                    TaskViewModel taskViewModel = (TaskViewModel) this.A02;
                    C5287MlS c5287MlS = (C5287MlS) this.A00;
                    Integer num = c5287MlS.A00;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        if (iIntValue == 0) {
                            taskViewModel.A0C(c5287MlS.A02, new C6635NPg(c5287MlS, 9));
                        } else if (iIntValue == 2) {
                            C6609NOg c6609NOgA01 = C6609NOg.A01(c5287MlS, 32);
                            Function0 function0 = c5287MlS.A02;
                            TaskViewModel.A06(taskViewModel);
                            1G9.A07(new NHk(function0, taskViewModel, c6609NOgA01, null, 4), taskViewModel.A00);
                        } else if (iIntValue == 1) {
                            TaskViewModel.A09(taskViewModel, c5287MlS.A03, c5287MlS.A02);
                        }
                    }
                } else {
                    4HW.A1R(this.A01);
                }
                break;
        }
    }
}
