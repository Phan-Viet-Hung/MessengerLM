package X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.widget.Toast;
import androidx.lifecycle.LifecycleOwnerKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.presence.note.ui.creation.NotesCreationFragment$replacePrompt$$inlined$CoroutineExceptionHandler$1;
import com.facebook.zero.zerobalance.ui.AutoflexDataAvailableScreen;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MnC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class DialogInterfaceOnClickListenerC5366MnC implements DialogInterface.OnClickListener {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public DialogInterfaceOnClickListenerC5366MnC(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:32:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b7  */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws 0S4 {
        ImagineVideoGeneration imagineVideoGeneration;
        String str;
        0Ko r2;
        Object value;
        C5290Mle c5290Mle;
        switch (this.$t) {
            case 0:
                csz.A0q(dialogInterface, 0);
                dialogInterface.dismiss();
                C3038Lmc c3038Lmc = (C3038Lmc) this.A01;
                C2413Lba c2413Lba = (C2413Lba) this.A00;
                3mt r9 = (3mt) 19I.A0F(c3038Lmc.A03);
                Context context = c3038Lmc.A00;
                1EB.A03(context, 131365);
                for (C2414Lbb c2414Lbb : c2413Lba.A02) {
                    long jA00 = c2414Lbb.A00.A00();
                    int i2 = (int) ((jA00 >>> 48) & 63);
                    if (i2 == 0) {
                        str = c2414Lbb.A01;
                        r2 = r9.A00;
                        if (r2 != null) {
                            r2.updateOverrideForParam(jA00, str);
                        }
                    } else if (i2 == 1) {
                        boolean z = Boolean.parseBoolean(c2414Lbb.A01);
                        0Ko r3 = r9.A00;
                        if (r3 != null) {
                            r3.updateOverrideForParam(jA00, z);
                        }
                    } else if (i2 == 2) {
                        long j = Long.parseLong(c2414Lbb.A01);
                        0Ko r4 = r9.A00;
                        if (r4 != null) {
                            r4.updateOverrideForParam(jA00, j);
                        }
                    } else if (i2 == 3 || i2 != 4) {
                        str = c2414Lbb.A01;
                        r2 = r9.A00;
                        if (r2 != null) {
                            r2.updateOverrideForParam(jA00, str);
                        }
                    } else {
                        double d = Double.parseDouble(c2414Lbb.A01);
                        0Ko r5 = r9.A00;
                        if (r5 != null) {
                            r5.updateOverrideForParam(jA00, d);
                        }
                    }
                    0K2 r6 = 18l.A0G(c3038Lmc.A01).A5Z("dogfooding_assistant");
                    if (r6.isSampled()) {
                        r6.A9w("activity_type", "override_mobile_config");
                        r6.EAs();
                    }
                }
                1Cz r7 = ANS.A0J();
                for (C2395LbI c2395LbI : c2413Lba.A03) {
                    072 r8 = 7Br.A0K(GraphQlCallInput.A02, (Object) null, "condition_name");
                    072.A00(r8, (Object) null, "experiment_name");
                    072.A00(r8, (Object) null, "qe_universe");
                    072.A00(r8, (Object) null, "user_id");
                    072.A00(r8, c2395LbI.A02, "qe_universe");
                    072.A00(r8, c2395LbI.A01, "experiment_name");
                    GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r8, c2395LbI.A00, "condition_name");
                    GraphQlQueryParamSet.A00(r8, graphQlQueryParamSetA0A, "data");
                    1dx r10 = 1cj.A00(graphQlQueryParamSetA0A, new 1cl(C2133LTa.class, "FBDogfoodingAssistantQuickExperimentOverrideMutation", (String) null, (String) null, "fbandroid", C6456NId.A00, 1964839257, 0, 1394716843L, 1394716843L, false));
                    FbUserSession fbUserSession = c3038Lmc.A01;
                    SettableFuture settableFutureA0l = HqD.A0l(r10, fbUserSession);
                    0K2 r11 = 1Nf.A00(fbUserSession).A5Z("dogfooding_assistant");
                    if (r11.isSampled()) {
                        r11.A9w("activity_type", "override_quick_experiment");
                        r11.EAs();
                    }
                    r7.A02(new KY0(0), settableFutureA0l);
                }
                List list = c3038Lmc.A04;
                if (!list.isEmpty()) {
                    QZ5 qz5 = new QZ5(list, (String) null, (String) null, 6, (DefaultConstructorMarker) null, 17);
                    GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                    graphQlQueryParamSetA0Q.A01(qz5, "data");
                    r7.A02(new KY0(1), HqD.A0l(1cj.A00(graphQlQueryParamSetA0Q, new 1cl(C2152LTt.class, "FBDogfoodingAssistantAdInjectionMutation", (String) null, "data", "fbandroid", C6453NIa.A00, -1626369501, 128, 2811691350L, 2811691350L, false)), c3038Lmc.A01));
                }
                Context applicationContext = context.getApplicationContext();
                csz.A0p(applicationContext);
                new 05q(applicationContext).A00.areNotificationsEnabled();
                Toast.makeText(applicationContext, "All overrides applied", 0).show();
                c3038Lmc.A06.invoke();
                return;
            case TonePalette.NEUTRAL /* 1 */:
                if (i == -1) {
                    ((MQS) this.A01).A09();
                    ((NTM) this.A00).finish();
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                NotesCreationFragment notesCreationFragment = (NotesCreationFragment) this.A01;
                1G9.A04(new NotesCreationFragment$replacePrompt$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, notesCreationFragment), new NIB(this.A00, notesCreationFragment, (5Bx) null, 68), LifecycleOwnerKt.getLifecycleScope(notesCreationFragment)).DtN(C6616NOn.A02(notesCreationFragment.getActivity(), notesCreationFragment, 136));
                return;
            case 3:
                Context context2 = (Context) this.A01;
                Intent intent = new Intent(context2, (Class<?>) AutoflexDataAvailableScreen.class);
                dialogInterface.dismiss();
                ((C5232MkB) this.A00).A00 = null;
                0e7.A09(context2, intent);
                return;
            case 4:
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) this.A01;
                Function0 function0 = (Function0) this.A00;
                NTH nth = imagineVideoViewModel.A0D;
                Integer num = 0Rv.A0j;
                ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
                String str2 = imagineVideoParams.A09;
                ImagineVideoResponse.Success success = null;
                nth.EBT(num, 0Rv.A00, str2, null, str2, null, null, "ImagineVideoViewModel", MTU.A00(imagineVideoParams), imagineVideoParams.A0C, ImagineVideoViewModel.A02(imagineVideoViewModel, null), false, true);
                if (imagineVideoViewModel.A0S && (imagineVideoGeneration = imagineVideoViewModel.A01) != null) {
                    csz.A0n(imagineVideoGeneration);
                    success = new ImagineVideoResponse.Success();
                    success.A00 = imagineVideoGeneration;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                ImagineVideoViewModel.A06(success, imagineVideoViewModel, new CancellationException("Finish without response"), function0);
                return;
            case 5:
                TaskViewModel taskViewModel = ((C2905LkT) this.A01).A02;
                MDQ mdq = (MDQ) ((List) this.A00).get(i);
                csz.A0q(mdq, 0);
                C5030Mfh c5030Mfh = taskViewModel.A02;
                C5030Mfh.A01(C5175MiF.A00(c5030Mfh), EnumC4232MHh.AI_TASK_MUTATION, EnumC4234MHj.CADENCE_WIDGET, c5030Mfh);
                C4816Mc8 c4816Mc8A00 = TaskViewModel.A00(taskViewModel);
                Yoq yoq = taskViewModel.A07;
                do {
                } while (!yoq.AYl(yoq.getValue(), C5308Mm6.A01(new C4816Mc8(mdq, c4816Mc8A00.A02, c4816Mc8A00.A03, c4816Mc8A00.A04, c4816Mc8A00.A05, c4816Mc8A00.A00), null, null, null, null, AbstractC1600L6t.A0q(yoq), null, null, 1019, false)));
                break;
            default:
                LDC ldc = ((M46) this.A01).A03;
                if (ldc == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                MDR mdr = (MDR) ((List) this.A00).get(i);
                csz.A0n(mdr);
                Yoq yoq2 = ldc.A06;
                do {
                    value = yoq2.getValue();
                    c5290Mle = (C5290Mle) value;
                } while (!yoq2.AYl(value, C5290Mle.A00(mdr, c5290Mle.A02, c5290Mle.A03, c5290Mle.A05, c5290Mle.A04, c5290Mle.A00, c5290Mle.A06)));
                break;
        }
        dialogInterface.dismiss();
    }
}
