.class final Leer;
.super Logp;
.source "PG"

# interfaces
.implements Lofi;


# instance fields
.field final synthetic a:Lhfc;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Lhfc;I)V
    .locals 0

    .line 1
    iput p2, p0, Leer;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Leer;->a:Lhfc;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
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
.method public final synthetic a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Leer;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lhej;->d:Lhej;

    .line 6
    .line 7
    iget-object v0, v0, Lhej;->e:Ljava/lang/String;

    .line 8
    .line 9
    iget-object p0, p0, Leer;->a:Lhfc;

    .line 10
    .line 11
    check-cast p0, Lheb;

    .line 12
    .line 13
    iget-object v1, p0, Lheb;->b:Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iget-object p0, p0, Lheb;->a:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v0, p0, v1}, Landroid/provider/DeviceConfig;->getBoolean(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_0
    sget-object v0, Lhej;->d:Lhej;

    .line 31
    .line 32
    iget-object v0, v0, Lhej;->e:Ljava/lang/String;

    .line 33
    .line 34
    iget-object p0, p0, Leer;->a:Lhfc;

    .line 35
    .line 36
    check-cast p0, Lhee;

    .line 37
    .line 38
    iget-object v1, p0, Lhee;->b:Ljava/lang/Integer;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    iget-object p0, p0, Lhee;->a:Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {v0, p0, v1}, Landroid/provider/DeviceConfig;->getInt(Ljava/lang/String;Ljava/lang/String;I)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
