.class public final synthetic Ljiu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzb;


# instance fields
.field public final synthetic a:Ljix;

.field public final synthetic b:Ljjz;


# direct methods
.method public synthetic constructor <init>(Ljix;Ljjz;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljiu;->a:Ljix;

    .line 5
    .line 6
    iput-object p2, p0, Ljiu;->b:Ljjz;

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
.method public final a()Lman;
    .locals 6

    .line 1
    iget-object v0, p0, Ljiu;->a:Ljix;

    .line 2
    .line 3
    iget-object v0, v0, Ljix;->c:Lnco;

    .line 4
    .line 5
    invoke-interface {v0}, Lnco;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljuv;

    .line 10
    .line 11
    sget-object v1, Ljuv;->a:Llob;

    .line 12
    .line 13
    invoke-virtual {v1}, Llns;->f()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Llnz;

    .line 18
    .line 19
    const-string v2, "send"

    .line 20
    .line 21
    const/16 v3, 0x1c

    .line 22
    .line 23
    const-string v4, "com/google/android/libraries/speech/transcription/recognition/logging/genericappflow/FakeAppFlowTransport"

    .line 24
    .line 25
    const-string v5, "FakeAppFlowTransport.java"

    .line 26
    .line 27
    invoke-interface {v1, v4, v2, v3, v5}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Llnz;

    .line 32
    .line 33
    iget-object v0, v0, Ljuv;->b:Ljka;

    .line 34
    .line 35
    iget-object v0, v0, Ljka;->a:Ljava/lang/String;

    .line 36
    .line 37
    iget-object p0, p0, Ljiu;->b:Ljjz;

    .line 38
    .line 39
    iget-object p0, p0, Ljjz;->a:Losl;

    .line 40
    .line 41
    const-string v2, "(%s) Generic AppFlow event: %s"

    .line 42
    .line 43
    invoke-interface {v1, v2, v0, p0}, Llnz;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    sget-object p0, Lmai;->a:Lman;

    .line 47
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
.end method
