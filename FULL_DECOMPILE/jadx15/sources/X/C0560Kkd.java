package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aiagent.messagingconsent.MobiClawE2EESearchRunner;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.memberpreviewhscroll.ThreadSettingsMemberPreviewHScrollRow;

/* JADX INFO: renamed from: X.Kkd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0560Kkd extends ct3 implements fum {
    public final int $t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0560Kkd(Object obj, int i) {
        Class<HtJ> cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.$t = i;
        switch (i) {
            case 0:
                cls = MobiClawE2EESearchRunner.MsysBackend.class;
                str = "filterLimitSharing(Lcom/facebook/messaging/aiagent/messagingconsent/MobiClawE2EESearchOutcome;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;";
                i2 = 0;
                i3 = 2;
                str2 = "filterLimitSharing";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                cls = LDK.class;
                str = "onBannerClick(Ljava/lang/String;Landroid/content/Context;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onBannerClick";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                cls = Jn8.class;
                str = "onSelectionChange(Lcom/facebook/messaging/aibot/digest/settings/audience/model/FriendsListItemUserUiModel;Z)V";
                i2 = 0;
                i3 = 2;
                str2 = "onSelectionChange";
                break;
            case 3:
                cls = I0W.class;
                str = "onChatDroppedInFolder(Ljava/lang/String;Ljava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onChatDroppedInFolder";
                break;
            case 4:
                cls = I0W.class;
                str = "onChatItemVisible(Lcom/facebook/messaging/aibot/threading/model/MetaAiThreadingChat$MetaAiThreadingChatItem;I)V";
                i2 = 0;
                i3 = 2;
                str2 = "onChatItemVisible";
                break;
            case 5:
                cls = I09.class;
                str = "onSearchResultVisible(Lcom/facebook/messaging/aibot/threading/search/data/SearchResultItem;I)Lkotlin/jvm/functions/Function0;";
                i2 = 0;
                i3 = 2;
                str2 = "onSearchResultVisible";
                break;
            case 6:
                cls = ThreadSettingsMemberPreviewHScrollRow.class;
                str = "onMemberClick(Lcom/facebook/user/model/UserKey;Landroid/view/View;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onMemberClick";
                break;
            case 7:
                cls = ThreadSettingsMemberPreviewHScrollRow.class;
                str = "onNoteClick(Lcom/facebook/messaging/groups/plugins/core/threadsettingsrow/memberpreview/ThreadSettingsMemberPreviewItem;Landroid/view/View;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onNoteClick";
                break;
            case 8:
                cls = 7Z6.class;
                str = "setMuseNotificationMuteUntil(JLkotlin/jvm/functions/Function1;)V";
                i2 = 0;
                i3 = 2;
                str2 = "setMuseNotificationMuteUntil";
                break;
            case 9:
                cls = Jj0.class;
                str = "onRowEligibilityEvaluated(Ljava/lang/String;Z)V";
                i2 = 0;
                i3 = 2;
                str2 = "onRowEligibilityEvaluated";
                break;
            default:
                cls = HtJ.class;
                str = "finishTimedOutSharedContentLoad(ILjava/util/List;)V";
                i2 = 0;
                i3 = 2;
                str2 = "finishTimedOutSharedContentLoad";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0246  */
    /* JADX WARN: Code duplicated, block: B:112:0x0268  */
    /* JADX WARN: Code duplicated, block: B:114:0x027f  */
    /* JADX WARN: Code duplicated, block: B:117:0x028c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0294  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:128:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:141:0x033d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0348  */
    /* JADX WARN: Code duplicated, block: B:146:0x0373  */
    /* JADX WARN: Code duplicated, block: B:179:0x0289 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:91:0x0209  */
    /* JADX WARN: Code duplicated, block: B:94:0x0220  */
    /* JADX WARN: Code duplicated, block: B:99:0x0232  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
          (r3v7 java.lang.Object) from 0x01ad: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:78:0x01b7, B:177:0x01ad] A[DONT_GENERATE, DONT_INLINE]
          (r3v7 java.lang.Object) from 0x01a3: CHECK_CAST (com.facebook.user.model.User) (r3v7 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r29, java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 1036
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0560Kkd.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
