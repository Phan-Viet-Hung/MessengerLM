package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptofiles.tabcontent.AdvancedCryptoSharedFilesTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptofiles.tabcontent.DownloadFileDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KOL implements Hn3 {
    public final /* synthetic */ 92g A00;
    public final /* synthetic */ Doc A01;

    public KOL(92g r1, Doc doc) {
        this.A00 = r1;
        this.A01 = doc;
    }

    public void EOO() {
        92g r0 = this.A00;
        Jmv jmv = r0.A01;
        4zi r5 = r0.A03;
        int i = this.A01.A00;
        csz.A0n(r5);
        if (i != 3) {
            AdvancedCryptoSharedFilesTabContentImplementation advancedCryptoSharedFilesTabContentImplementation = jmv.A03.A00;
            Parcelable parcelable = advancedCryptoSharedFilesTabContentImplementation.A0A;
            csz.A0n(parcelable);
            DownloadFileDialogFragment downloadFileDialogFragment = new DownloadFileDialogFragment();
            Bundle bundleA06 = 001.A06();
            bundleA06.putParcelable("thread_key_data_key", parcelable);
            bundleA06.putParcelable("file_key", (Parcelable) QJb.A0x(r5.A00));
            downloadFileDialogFragment.setArguments(bundleA06);
            downloadFileDialogFragment.A1L(advancedCryptoSharedFilesTabContentImplementation.A00, "download_file_dialog");
            advancedCryptoSharedFilesTabContentImplementation.A0C.A0E(advancedCryptoSharedFilesTabContentImplementation.A02, AdvancedCryptoSharedFilesTabContentImplementation.A0G);
            return;
        }
        FbUserSession fbUserSession = jmv.A01;
        Context context = jmv.A00;
        MigColorScheme migColorScheme = jmv.A04;
        190.A03(82008);
        19I r4 = 19h.A00(66204);
        HvU hvUA03 = 7lj.A03(context, migColorScheme);
        HqB.A0o(context, hvUA03, 2132027729);
        HqB.A0n(context, hvUA03, 2132027728);
        hvUA03.A0J(K80.A00, context.getString(2132022458));
        hvUA03.A0H(new K89(12, context, fbUserSession, r4), context.getString(2132027002));
        hvUA03.A0E();
    }

    public void EOQ() {
        92g r0 = this.A00;
        Jmv jmv = r0.A01;
        csz.A0n(r0.A03);
        AdvancedCryptoSharedFilesTabContentImplementation advancedCryptoSharedFilesTabContentImplementation = jmv.A03.A00;
        ((Cu5) 19I.A0F(advancedCryptoSharedFilesTabContentImplementation.A04)).A00(JHM.A0c, advancedCryptoSharedFilesTabContentImplementation.A02, advancedCryptoSharedFilesTabContentImplementation.A0A, 8);
    }
}
