.class public final synthetic Lgcm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field private final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lgcm;->a:I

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 4

    .line 1
    iget p0, p0, Lgcm;->a:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    check-cast p1, Ljava/util/concurrent/TimeoutException;

    .line 7
    .line 8
    sget-object p0, Lgcp;->a:Llph;

    .line 9
    .line 10
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Llpe;

    .line 15
    .line 16
    const-string p1, "extractContentSyncInternal"

    .line 17
    .line 18
    const/16 v1, 0x2bc

    .line 19
    .line 20
    const-string v2, "com/google/android/apps/miphone/aiai/screencontent/connector/ContentSuggestionsConnectorImpl"

    .line 21
    .line 22
    const-string v3, "ContentSuggestionsConnectorImpl.java"

    .line 23
    .line 24
    invoke-interface {p0, v2, p1, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Llpe;

    .line 29
    .line 30
    const-string p1, "Timed out waiting for Bitmap ContentInfo to be updated."

    .line 31
    .line 32
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_0
    check-cast p1, Ljava/util/concurrent/CancellationException;

    .line 41
    .line 42
    sget-object p0, Lgcp;->a:Llph;

    .line 43
    .line 44
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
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
