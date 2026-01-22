.class public final synthetic Ljtm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljtn;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljtn;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljtm;->a:Ljtn;

    .line 5
    .line 6
    iput p2, p0, Ljtm;->b:I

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
.method public final run()V
    .locals 5

    .line 1
    sget-object v0, Ljto;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llnz;

    .line 8
    .line 9
    const-string v1, "scheduleSpeechInputCompleteSilenceLengthTimeout"

    .line 10
    .line 11
    const/16 v2, 0x154

    .line 12
    .line 13
    const-string v3, "com/google/android/libraries/speech/transcription/recognition/RecognitionClient$SpeechAndMicrophoneListener"

    .line 14
    .line 15
    const-string v4, "RecognitionClient.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llnz;

    .line 22
    .line 23
    const-string v1, "%d ms silence timeout reached - closing mic"

    .line 24
    .line 25
    iget v2, p0, Ljtm;->b:I

    .line 26
    .line 27
    invoke-interface {v0, v1, v2}, Llnz;->t(Ljava/lang/String;I)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Ljtm;->a:Ljtn;

    .line 31
    .line 32
    iget-object p0, p0, Ljtn;->f:Ljto;

    .line 33
    .line 34
    iget-object p0, p0, Ljto;->f:Ljuu;

    .line 35
    .line 36
    invoke-interface {p0}, Ljuu;->d()V

    .line 37
    .line 38
    .line 39
    return-void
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
.end method
