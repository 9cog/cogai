.class final Ldfz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Ldgb;


# direct methods
.method public constructor <init>(Ldgb;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldfz;->a:Ldgb;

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
.method public final a(Ljava/lang/Throwable;)V
    .locals 8

    .line 1
    instance-of v0, p1, Ljava/util/concurrent/CancellationException;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ldgb;->a:Llph;

    .line 6
    .line 7
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v4, "onFailure"

    .line 12
    .line 13
    const/16 v5, 0x42

    .line 14
    .line 15
    const-string v2, "onFailure(): Unexpected error running tee loop"

    .line 16
    .line 17
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioTeeImpl$1"

    .line 18
    .line 19
    const-string v6, "VoiceCallAudioTeeImpl.java"

    .line 20
    .line 21
    move-object v7, p1

    .line 22
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Ldfz;->a:Ldgb;

    .line 26
    .line 27
    invoke-virtual {p0}, Ldgb;->b()V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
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

.method public final b(Ljava/lang/Object;)V
    .locals 4

    .line 1
    sget-object p1, Ldgb;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Llpe;

    .line 8
    .line 9
    const-string v0, "onSuccess"

    .line 10
    .line 11
    const/16 v1, 0x3b

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/tee/impl/VoiceCallAudioTeeImpl$1"

    .line 14
    .line 15
    const-string v3, "VoiceCallAudioTeeImpl.java"

    .line 16
    .line 17
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Llpe;

    .line 22
    .line 23
    const-string v0, "Finished processing - stopping the tee."

    .line 24
    .line 25
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Ldfz;->a:Ldgb;

    .line 29
    .line 30
    invoke-virtual {p0}, Ldgb;->b()V

    .line 31
    .line 32
    .line 33
    return-void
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
