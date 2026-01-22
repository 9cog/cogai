.class public final synthetic Lanj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroidx/window/reflection/Consumer2;


# instance fields
.field public final synthetic a:Lanp;

.field public final synthetic b:Lanm;


# direct methods
.method public synthetic constructor <init>(Lanp;Lanm;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lanj;->a:Lanp;

    .line 5
    .line 6
    iput-object p2, p0, Lanj;->b:Lanm;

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
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    const-string v0, "splitInfoList"

    .line 4
    .line 5
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lanj;->b:Lanm;

    .line 9
    .line 10
    iget-object v0, v0, Lanm;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lamt;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lamt;->a(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lanj;->a:Lanp;

    .line 18
    .line 19
    invoke-interface {p0}, Lanp;->b()V

    .line 20
    .line 21
    .line 22
    return-void
    .line 23
    .line 24
    .line 25
.end method
