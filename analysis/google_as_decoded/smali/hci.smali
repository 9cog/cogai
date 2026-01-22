.class final Lhci;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/service/contentcapture/DataShareReadAdapter;


# instance fields
.field final synthetic a:Lbrl;


# direct methods
.method public constructor <init>(Lbrl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lhci;->a:Lbrl;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final onError(I)V
    .locals 4

    .line 1
    sget-object p0, Lhcj;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Llpe;

    .line 8
    .line 9
    const-string v0, "onError"

    .line 10
    .line 11
    const/16 v1, 0x62

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/visualcortex/datashare/DataShareRouter$1"

    .line 14
    .line 15
    const-string v3, "DataShareRouter.java"

    .line 16
    .line 17
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llpe;

    .line 22
    .line 23
    const-string v0, "Error: Session failed with error %d"

    .line 24
    .line 25
    invoke-interface {p0, v0, p1}, Llpe;->t(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    return-void
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final onStart(Landroid/os/ParcelFileDescriptor;)V
    .locals 7

    .line 1
    :try_start_0
    iget-object p0, p0, Lhci;->a:Lbrl;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lbrl;->d(Landroid/os/ParcelFileDescriptor;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p0

    .line 8
    move-object v6, p0

    .line 9
    sget-object p0, Lhcj;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v3, "onStart"

    .line 16
    .line 17
    const/16 v4, 0x5c

    .line 18
    .line 19
    const-string v1, "Failed to process file."

    .line 20
    .line 21
    const-string v2, "com/google/android/apps/miphone/aiai/visualcortex/datashare/DataShareRouter$1"

    .line 22
    .line 23
    const-string v5, "DataShareRouter.java"

    .line 24
    .line 25
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    return-void
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
