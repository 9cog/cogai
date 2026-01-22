.class public abstract Lw5/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final d:Ljava/util/Map;

.field public static final e:Ljava/util/Map;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ly5/a;

.field private final c:Lx5/l;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-class v0, Ly5/a;

    new-instance v1, Ljava/util/EnumMap;

    invoke-direct {v1, v0}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    sput-object v1, Lw5/b;->d:Ljava/util/Map;

    new-instance v1, Ljava/util/EnumMap;

    invoke-direct {v1, v0}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    sput-object v1, Lw5/b;->e:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p1, p0, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lw5/b;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lw5/b;

    iget-object v1, p0, Lw5/b;->a:Ljava/lang/String;

    iget-object v3, p1, Lw5/b;->a:Ljava/lang/String;

    invoke-static {v1, v3}, Lb3/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lw5/b;->b:Ly5/a;

    iget-object v3, p1, Lw5/b;->b:Ly5/a;

    invoke-static {v1, v3}, Lb3/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lw5/b;->c:Lx5/l;

    iget-object p1, p1, Lw5/b;->c:Lx5/l;

    invoke-static {v1, p1}, Lb3/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    return v0

    :cond_2
    return v2
.end method

.method public hashCode()I
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [Ljava/lang/Object;

    iget-object v1, p0, Lw5/b;->a:Ljava/lang/String;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    iget-object v1, p0, Lw5/b;->b:Ly5/a;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    iget-object v1, p0, Lw5/b;->c:Lx5/l;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    invoke-static {v0}, Lb3/q;->b([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    const-string v0, "RemoteModel"

    invoke-static {v0}, Lp3/b;->a(Ljava/lang/String;)Lp3/d1;

    move-result-object v0

    iget-object v1, p0, Lw5/b;->a:Ljava/lang/String;

    const-string v2, "modelName"

    invoke-virtual {v0, v2, v1}, Lp3/d1;->a(Ljava/lang/String;Ljava/lang/Object;)Lp3/d1;

    iget-object v1, p0, Lw5/b;->b:Ly5/a;

    const-string v2, "baseModel"

    invoke-virtual {v0, v2, v1}, Lp3/d1;->a(Ljava/lang/String;Ljava/lang/Object;)Lp3/d1;

    iget-object v1, p0, Lw5/b;->c:Lx5/l;

    const-string v2, "modelType"

    invoke-virtual {v0, v2, v1}, Lp3/d1;->a(Ljava/lang/String;Ljava/lang/Object;)Lp3/d1;

    invoke-virtual {v0}, Lp3/d1;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
