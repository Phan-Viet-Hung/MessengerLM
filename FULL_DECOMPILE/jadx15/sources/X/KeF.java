package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aiagent.messagingconsent.MobiClawE2EESearchRunner;
import com.facebook.messaging.aibot.threading.chats.data.MetaAiFolderGraphQLRepository;
import com.facebook.messaging.friending.immersiveprofile.viewmodel.ImmersiveProfileViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.mutators.DeleteThreadsHelper;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeF extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeF(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A07 = obj;
    }

    public static Object A00(Object obj, KeF keF) {
        keF.A06 = obj;
        keF.A00 |= Integer.MIN_VALUE;
        return keF.A07;
    }

    public final Object invokeSuspend(Object obj) {
        switch (this.$t) {
            case 0:
                return ((MobiClawE2EESearchRunner) A00(obj, this)).A05((List) null, this, (Function0) null, (Function0) null, (Function0) null, (Function1) null);
            case TonePalette.NEUTRAL /* 1 */:
                return MetaAiFolderGraphQLRepository.A02((GrR) null, (MetaAiFolderGraphQLRepository) A00(obj, this), (String) null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ((MetaAiFolderGraphQLRepository) A00(obj, this)).Acj((GrR) null, (String) null, this);
            case 3:
                return MetaAiFolderGraphQLRepository.A05((MetaAiFolderGraphQLRepository) A00(obj, this), (String) null, (String) null, this);
            case 4:
                return ImmersiveProfileViewModel.A00((Context) null, (8eU) null, (FbUserSession) null, (ImmersiveProfileViewModel) A00(obj, this), (ThreadKey) null, (User) null, this);
            default:
                return DeleteThreadsHelper.A00((FbUserSession) null, (DeleteThreadsHelper) A00(obj, this), (ImmutableList) null, (SettableFuture) null, this);
        }
    }
}
