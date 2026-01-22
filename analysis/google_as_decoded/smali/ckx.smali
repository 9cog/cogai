.class final Lckx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/os/IBinder$DeathRecipient;


# instance fields
.field final synthetic a:Landroid/os/IBinder;

.field final synthetic b:Lpac;


# direct methods
.method public constructor <init>(Landroid/os/IBinder;Lpac;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lckx;->a:Landroid/os/IBinder;

    .line 2
    .line 3
    iput-object p2, p0, Lckx;->b:Lpac;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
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
    .line 26
    .line 27
    .line 28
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
.end method


# virtual methods
.method public final binderDied()V
    .locals 5

    .line 1
    sget-object v0, Lckz;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "binderDied"

    .line 10
    .line 11
    const/16 v2, 0x52

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/downloadservice/bind/CaptionsDownloadServiceBindingUtils$2"

    .line 14
    .line 15
    const-string v4, "CaptionsDownloadServiceBindingUtils.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "binderDied(): binder died, updating listener."

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lckx;->a:Landroid/os/IBinder;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-interface {v0, p0, v1}, Landroid/os/IBinder;->unlinkToDeath(Landroid/os/IBinder$DeathRecipient;I)Z

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lckx;->b:Lpac;

    .line 35
    .line 36
    iget-object p0, p0, Lpac;->a:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lihp;

    .line 39
    .line 40
    invoke-virtual {p0}, Lihp;->d()V

    .line 41
    .line 42
    .line 43
    return-void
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
.end method
