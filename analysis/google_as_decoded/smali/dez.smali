.class public final synthetic Ldez;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llab;


# instance fields
.field public final synthetic a:Ldfc;


# direct methods
.method public synthetic constructor <init>(Ldfc;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldez;->a:Ldfc;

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
.method public final a()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object p0, p0, Ldez;->a:Ldfc;

    .line 2
    .line 3
    iget-object v0, p0, Ldfc;->g:Lcrk;

    .line 4
    .line 5
    iget-object v1, p0, Ldfc;->f:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lcrk;->d(Ljava/util/Locale;)Lman;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lmaf;->q(Lman;)Lmaf;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Ldev;

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    invoke-direct {v1, p0, v2}, Ldev;-><init>(Ldfc;I)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Ldfc;->b:Lmaq;

    .line 22
    .line 23
    const-class v3, Ljava/io/IOException;

    .line 24
    .line 25
    invoke-static {v0, v3, v1, v2}, Llxz;->h(Lman;Ljava/lang/Class;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Ldev;

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-direct {v1, p0, v2}, Ldev;-><init>(Ldfc;I)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Ldfc;->b:Lmaq;

    .line 36
    .line 37
    invoke-static {v0, v1, p0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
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
