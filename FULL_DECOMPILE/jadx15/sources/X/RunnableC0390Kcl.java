package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.Kcl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0390Kcl implements Runnable {
    public static final String __redex_internal_original_name = "ThreadSettingsLiveData$update$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ JRl A02;
    public final /* synthetic */ HtJ A03;
    public final /* synthetic */ boolean A04;

    public RunnableC0390Kcl(FbUserSession fbUserSession, JRl jRl, HtJ htJ, int i, boolean z) {
        this.A04 = z;
        this.A03 = htJ;
        this.A00 = i;
        this.A01 = fbUserSession;
        this.A02 = jRl;
    }

    /* JADX WARN: Code duplicated, block: B:189:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:215:0x047f  */
    /* JADX WARN: Code duplicated, block: B:227:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:230:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:234:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:237:0x04dc A[Catch: all -> 0x0533, TryCatch #2 {, blocks: (B:235:0x04d8, B:237:0x04dc, B:239:0x04eb, B:242:0x04f9, B:244:0x04ff, B:247:0x050f), top: B:277:0x04d8 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x04eb A[Catch: all -> 0x0533, TryCatch #2 {, blocks: (B:235:0x04d8, B:237:0x04dc, B:239:0x04eb, B:242:0x04f9, B:244:0x04ff, B:247:0x050f), top: B:277:0x04d8 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x04ff A[Catch: all -> 0x0533, TryCatch #2 {, blocks: (B:235:0x04d8, B:237:0x04dc, B:239:0x04eb, B:242:0x04f9, B:244:0x04ff, B:247:0x050f), top: B:277:0x04d8 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x050e  */
    /* JADX WARN: Code duplicated, block: B:275:0x01a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x04d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:0x0375 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x04be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:? A[LOOP:1: B:228:0x04ac->B:296:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0126 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x0128  */
    /* JADX WARN: Code duplicated, block: B:66:0x0131 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x015b A[Catch: all -> 0x0530, TryCatch #0 {, blocks: (B:15:0x007a, B:19:0x0080, B:21:0x0085, B:23:0x008b, B:25:0x0093, B:28:0x0099, B:30:0x00a3, B:31:0x00a5, B:36:0x00b3, B:37:0x00b5, B:39:0x00bf, B:41:0x00ce, B:44:0x00de, B:46:0x00e4, B:48:0x00f2, B:54:0x0105, B:56:0x0113, B:64:0x0129, B:67:0x0133, B:68:0x0137, B:70:0x013c, B:72:0x013f, B:73:0x0144, B:74:0x0146, B:76:0x0149, B:77:0x014a, B:251:0x051f, B:258:0x0526, B:257:0x0525, B:78:0x015b, B:80:0x0178, B:82:0x0182, B:85:0x018f, B:86:0x01a6, B:99:0x01f0, B:254:0x0522, B:107:0x0211, B:109:0x0216, B:111:0x021c, B:113:0x0224, B:87:0x01a7, B:89:0x01af, B:91:0x01b7, B:93:0x01bd, B:94:0x01c2, B:96:0x01d7, B:97:0x01db, B:98:0x01ea, B:69:0x0138, B:75:0x0147), top: B:274:0x007a, inners: #1, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0178 A[Catch: all -> 0x0530, TryCatch #0 {, blocks: (B:15:0x007a, B:19:0x0080, B:21:0x0085, B:23:0x008b, B:25:0x0093, B:28:0x0099, B:30:0x00a3, B:31:0x00a5, B:36:0x00b3, B:37:0x00b5, B:39:0x00bf, B:41:0x00ce, B:44:0x00de, B:46:0x00e4, B:48:0x00f2, B:54:0x0105, B:56:0x0113, B:64:0x0129, B:67:0x0133, B:68:0x0137, B:70:0x013c, B:72:0x013f, B:73:0x0144, B:74:0x0146, B:76:0x0149, B:77:0x014a, B:251:0x051f, B:258:0x0526, B:257:0x0525, B:78:0x015b, B:80:0x0178, B:82:0x0182, B:85:0x018f, B:86:0x01a6, B:99:0x01f0, B:254:0x0522, B:107:0x0211, B:109:0x0216, B:111:0x021c, B:113:0x0224, B:87:0x01a7, B:89:0x01af, B:91:0x01b7, B:93:0x01bd, B:94:0x01c2, B:96:0x01d7, B:97:0x01db, B:98:0x01ea, B:69:0x0138, B:75:0x0147), top: B:274:0x007a, inners: #1, #3, #7 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x018e  */
    /* JADX WARN: Code duplicated, block: B:89:0x01af A[Catch: all -> 0x0521, TryCatch #1 {all -> 0x0521, blocks: (B:87:0x01a7, B:89:0x01af, B:91:0x01b7, B:93:0x01bd, B:94:0x01c2, B:96:0x01d7, B:97:0x01db, B:98:0x01ea), top: B:275:0x01a7, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01bd A[Catch: all -> 0x0521, TryCatch #1 {all -> 0x0521, blocks: (B:87:0x01a7, B:89:0x01af, B:91:0x01b7, B:93:0x01bd, B:94:0x01c2, B:96:0x01d7, B:97:0x01db, B:98:0x01ea), top: B:275:0x01a7, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01d7 A[Catch: all -> 0x0521, TryCatch #1 {all -> 0x0521, blocks: (B:87:0x01a7, B:89:0x01af, B:91:0x01b7, B:93:0x01bd, B:94:0x01c2, B:96:0x01d7, B:97:0x01db, B:98:0x01ea), top: B:275:0x01a7, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01ea A[Catch: all -> 0x0521, TRY_LEAVE, TryCatch #1 {all -> 0x0521, blocks: (B:87:0x01a7, B:89:0x01af, B:91:0x01b7, B:93:0x01bd, B:94:0x01c2, B:96:0x01d7, B:97:0x01db, B:98:0x01ea), top: B:275:0x01a7, outer: #0 }] */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0526, code lost:
    
        throw r0;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:244:0x04ff, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 1334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC0390Kcl.run():void");
    }
}
