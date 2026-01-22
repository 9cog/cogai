.class final Lgqu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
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
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    sget-object p0, Lgqv;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Llpe;

    .line 8
    .line 9
    const-string p1, "onFailure"

    .line 10
    .line 11
    const/16 v0, 0x77

    .line 12
    .line 13
    const-string v1, "com/google/android/apps/miphone/aiai/textclassifier/model/tokenizer/impl/SentencePieceTokenizerModelManagerImpl$1"

    .line 14
    .line 15
    const-string v2, "SentencePieceTokenizerModelManagerImpl.java"

    .line 16
    .line 17
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llpe;

    .line 22
    .line 23
    const-string p1, "[SentencePieceTokenizerModelManagerImpl]: downloadNewModel: Model download failed."

    .line 24
    .line 25
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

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

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lgpe;

    .line 2
    .line 3
    sget-object p0, Lgqv;->a:Llph;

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
    const-string v0, "onSuccess"

    .line 12
    .line 13
    const/16 v1, 0x6f

    .line 14
    .line 15
    const-string v2, "com/google/android/apps/miphone/aiai/textclassifier/model/tokenizer/impl/SentencePieceTokenizerModelManagerImpl$1"

    .line 16
    .line 17
    const-string v3, "SentencePieceTokenizerModelManagerImpl.java"

    .line 18
    .line 19
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Llpe;

    .line 24
    .line 25
    iget-boolean p1, p1, Lgpe;->b:Z

    .line 26
    .line 27
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-string v0, "[SentencePieceTokenizerModelManagerImpl]: downloadNewModel: Model download satuts is: %s."

    .line 32
    .line 33
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void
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
