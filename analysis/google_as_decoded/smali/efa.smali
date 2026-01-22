.class public final Lefa;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llqs;


# instance fields
.field private final a:Lhdy;


# direct methods
.method public constructor <init>(Lhdy;)V
    .locals 1

    .line 1
    const-string v0, "configReader"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lefa;->a:Lhdy;

    .line 10
    .line 11
    return-void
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
.method public final a(Ljava/lang/String;)Llpp;
    .locals 1

    .line 1
    const-string v0, "loggingClassName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Leez;

    .line 7
    .line 8
    iget-object p0, p0, Lefa;->a:Lhdy;

    .line 9
    .line 10
    invoke-direct {v0, p0, p1}, Leez;-><init>(Lhdy;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-object v0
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
