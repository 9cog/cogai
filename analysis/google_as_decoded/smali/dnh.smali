.class final Ldnh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Ljava/lang/Runnable;

.field final synthetic b:Ljava/util/Locale;


# direct methods
.method public constructor <init>(Ljava/lang/Runnable;Ljava/util/Locale;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldnh;->a:Ljava/lang/Runnable;

    .line 2
    .line 3
    iput-object p2, p0, Ldnh;->b:Ljava/util/Locale;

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
.method public final a(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    sget-object v0, Ldnn;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Llpe;

    .line 14
    .line 15
    const-string v0, "onFailure"

    .line 16
    .line 17
    const/16 v1, 0x494

    .line 18
    .line 19
    const-string v2, "com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper$2"

    .line 20
    .line 21
    const-string v3, "MultilangCaptionsBoxLayoutHelper.java"

    .line 22
    .line 23
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Llpe;

    .line 28
    .line 29
    const-string v0, "Error checking if locale %s needs download"

    .line 30
    .line 31
    iget-object v1, p0, Ldnh;->b:Ljava/util/Locale;

    .line 32
    .line 33
    invoke-interface {p1, v0, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, Ldnh;->a:Ljava/lang/Runnable;

    .line 37
    .line 38
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 39
    .line 40
    .line 41
    return-void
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

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p0, p0, Ldnh;->a:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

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
.end method
