.class final Lceu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lcev;


# direct methods
.method public constructor <init>(Lcev;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lceu;->a:Lcev;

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
    .locals 3

    .line 1
    instance-of v0, p1, Lceb;

    .line 2
    .line 3
    iget-object p0, p0, Lceu;->a:Lcev;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Lceb;

    .line 8
    .line 9
    iget-object p0, p0, Lcev;->b:Lcef;

    .line 10
    .line 11
    invoke-interface {p0, p1}, Lcef;->d(Lceb;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    new-instance v0, Lceb;

    .line 16
    .line 17
    const-string v1, "Unexpected error"

    .line 18
    .line 19
    const/4 v2, 0x7

    .line 20
    invoke-direct {v0, v1, p1, v2}, Lceb;-><init>(Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcev;->b:Lcef;

    .line 24
    .line 25
    invoke-interface {p0, v0}, Lcef;->d(Lceb;)V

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

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    sget-object p0, Lcev;->a:Llph;

    .line 4
    .line 5
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Llpe;

    .line 10
    .line 11
    const-string p1, "onSuccess"

    .line 12
    .line 13
    const/16 v0, 0x9c

    .line 14
    .line 15
    const-string v1, "com/google/android/apps/miphone/aiai/captions/audio/soundrecognition/impl/SoundRecognitionSessionImpl$2"

    .line 16
    .line 17
    const-string v2, "SoundRecognitionSessionImpl.java"

    .line 18
    .line 19
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Llpe;

    .line 24
    .line 25
    const-string p1, "startSoundRecognition(): Finished sound recognition"

    .line 26
    .line 27
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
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
