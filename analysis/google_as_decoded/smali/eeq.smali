.class public final synthetic Leeq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/provider/DeviceConfig$OnPropertiesChangedListener;


# direct methods
.method public synthetic constructor <init>()V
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
.method public final onPropertiesChanged(Landroid/provider/DeviceConfig$Properties;)V
    .locals 0

    .line 1
    sget-object p0, Lees;->a:Lees;

    .line 2
    .line 3
    const-string p0, "it"

    .line 4
    .line 5
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/provider/DeviceConfig$Properties;->getKeyset()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string p1, "BoundedExecutors__"

    .line 13
    .line 14
    invoke-static {p0, p1}, Lhfc;->h(Ljava/util/Collection;Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    sget-object p0, Lflj;->a:Llph;

    .line 21
    .line 22
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string p1, "Bounded executors experiment flags were changed"

    .line 27
    .line 28
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lees;->a:Lees;

    .line 32
    .line 33
    invoke-virtual {p0}, Lhdv;->d()V

    .line 34
    .line 35
    .line 36
    :cond_0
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
