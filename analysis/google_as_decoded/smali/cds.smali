.class final Lcds;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcom/google/mediapipe/framework/PacketCallback;


# instance fields
.field final synthetic a:Lcdt;


# direct methods
.method public constructor <init>(Lcdt;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcds;->a:Lcdt;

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
.method public final process(Lcom/google/mediapipe/framework/Packet;)V
    .locals 7

    .line 1
    :try_start_0
    invoke-virtual {p1}, Lcom/google/mediapipe/framework/Packet;->getNativeHandle()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lcom/google/mediapipe/framework/PacketGetter;->nativeGetProtoBytes(J)[B

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {}, Lmnl;->a()Lmnl;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lnce;->a:Lnce;

    .line 14
    .line 15
    invoke-static {v1, p1, v0}, Lmnz;->parseFrom(Lmnz;[BLmnl;)Lmnz;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lnce;

    .line 20
    .line 21
    iget-object p0, p0, Lcds;->a:Lcdt;

    .line 22
    .line 23
    iget-object p0, p0, Lcdt;->d:Lcdp;

    .line 24
    .line 25
    new-instance v0, Lcdo;

    .line 26
    .line 27
    invoke-direct {v0, p1}, Lcdo;-><init>(Lnce;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p1, Lnce;->e:Lmzz;

    .line 31
    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    sget-object p1, Lmzz;->a:Lmzz;

    .line 35
    .line 36
    :cond_0
    invoke-interface {p0, v0, p1}, Lcdp;->aU(Lcdo;Lmzz;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :catch_0
    move-exception p0

    .line 41
    move-object v6, p0

    .line 42
    sget-object p0, Lcdt;->a:Llph;

    .line 43
    .line 44
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v3, "process"

    .line 49
    .line 50
    const/16 v4, 0xed

    .line 51
    .line 52
    const-string v1, "Parse EmotionResults packet error."

    .line 53
    .line 54
    const-string v2, "com/google/android/apps/miphone/aiai/captions/audio/emotionrecognition/ecimpl/CascadeEmotionRecognizer$1"

    .line 55
    .line 56
    const-string v5, "CascadeEmotionRecognizer.java"

    .line 57
    .line 58
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    return-void
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
