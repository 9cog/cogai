.class public final Lfeg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lfdc;


# instance fields
.field private final a:Lewi;

.field private final b:Lewi;


# direct methods
.method public constructor <init>()V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v9, Lewi;

    .line 7
    .line 8
    sget-object v2, Levx;->b:Levx;

    .line 9
    .line 10
    invoke-static {}, Landroid/os/Process;->myUserHandle()Landroid/os/UserHandle;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Landroid/os/UserHandle;->getIdentifier()I

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    const/4 v7, 0x0

    .line 19
    const/16 v8, 0x30

    .line 20
    .line 21
    const-string v3, "com.google.android.dialer"

    .line 22
    .line 23
    const-string v4, "com.google.android.dialer.extensions.GoogleDialtactsActivity"

    .line 24
    .line 25
    const/4 v6, 0x0

    .line 26
    move-object v1, v9

    .line 27
    invoke-direct/range {v1 .. v8}, Lewi;-><init>(Levx;Ljava/lang/String;Ljava/lang/String;ILandroid/content/pm/ShortcutInfo;FI)V

    .line 28
    .line 29
    .line 30
    iput-object v9, v0, Lfeg;->a:Lewi;

    .line 31
    .line 32
    new-instance v1, Lewi;

    .line 33
    .line 34
    sget-object v11, Levx;->b:Levx;

    .line 35
    .line 36
    invoke-static {}, Landroid/os/Process;->myUserHandle()Landroid/os/UserHandle;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Landroid/os/UserHandle;->getIdentifier()I

    .line 41
    .line 42
    .line 43
    move-result v14

    .line 44
    const/16 v16, 0x0

    .line 45
    .line 46
    const/16 v17, 0x30

    .line 47
    .line 48
    const-string v12, "com.google.android.GoogleCamera"

    .line 49
    .line 50
    const-string v13, "com.android.camera.CameraLauncher"

    .line 51
    .line 52
    const/4 v15, 0x0

    .line 53
    move-object v10, v1

    .line 54
    invoke-direct/range {v10 .. v17}, Lewi;-><init>(Levx;Ljava/lang/String;Ljava/lang/String;ILandroid/content/pm/ShortcutInfo;FI)V

    .line 55
    .line 56
    .line 57
    iput-object v1, v0, Lfeg;->b:Lewi;

    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public final e(Lewx;)Lewx;
    .locals 3

    .line 1
    const-string v0, "predictionUpdate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lewx;->b:Ljava/util/List;

    .line 7
    .line 8
    iget-object v1, p0, Lfeg;->a:Lewi;

    .line 9
    .line 10
    invoke-interface {v0, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lfeg;->b:Lewi;

    .line 14
    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iget-object v2, p0, Lfeg;->a:Lewi;

    .line 20
    .line 21
    invoke-interface {v0, v1, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    iget-object p0, p0, Lfeg;->b:Lewi;

    .line 26
    .line 27
    invoke-interface {v0, v1, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-object p1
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
