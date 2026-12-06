package X;

import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.ui.consumption.common.NotePromptDeletionConfirmationDialog$showDialog$2$onClick$$inlined$CoroutineExceptionHandler$1;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: renamed from: X.MnI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DialogInterfaceOnClickListenerC5372MnI implements DialogInterface.OnClickListener {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Fragment A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ 19I A04;
    public final /* synthetic */ 0V3 A05;
    public final /* synthetic */ 0V3 A06;
    public final /* synthetic */ Function0 A07;

    public DialogInterfaceOnClickListenerC5372MnI(Context context, Fragment fragment, FbUserSession fbUserSession, 19I r4, 0V3 r5, 0V3 r6, Function0 function0, long j) {
        this.A02 = fragment;
        this.A01 = context;
        this.A06 = r5;
        this.A03 = fbUserSession;
        this.A00 = j;
        this.A07 = function0;
        this.A04 = r4;
        this.A05 = r6;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.A02);
        Context context = this.A01;
        0V3 r7 = this.A06;
        NotePromptDeletionConfirmationDialog$showDialog$2$onClick$$inlined$CoroutineExceptionHandler$1 notePromptDeletionConfirmationDialog$showDialog$2$onClick$$inlined$CoroutineExceptionHandler$1 = new NotePromptDeletionConfirmationDialog$showDialog$2$onClick$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, context, r7);
        FbUserSession fbUserSession = this.A03;
        long j = this.A00;
        1G9.A06(notePromptDeletionConfirmationDialog$showDialog$2$onClick$$inlined$CoroutineExceptionHandler$1, new STT(context, fbUserSession, this.A04, r7, this.A05, this.A07, (5Bx) null, 3, j), lifecycleScope);
    }
}
