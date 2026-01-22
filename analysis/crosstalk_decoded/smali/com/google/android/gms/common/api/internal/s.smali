.class final Lcom/google/android/gms/common/api/internal/s;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:La3/b;

.field private final b:Ly2/c;


# direct methods
.method synthetic constructor <init>(La3/b;Ly2/c;La3/n;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/common/api/internal/s;->a:La3/b;

    iput-object p2, p0, Lcom/google/android/gms/common/api/internal/s;->b:Ly2/c;

    return-void
.end method

.method static bridge synthetic a(Lcom/google/android/gms/common/api/internal/s;)Ly2/c;
    .locals 0

    iget-object p0, p0, Lcom/google/android/gms/common/api/internal/s;->b:Ly2/c;

    return-object p0
.end method

.method static bridge synthetic b(Lcom/google/android/gms/common/api/internal/s;)La3/b;
    .locals 0

    iget-object p0, p0, Lcom/google/android/gms/common/api/internal/s;->a:La3/b;

    return-object p0
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    instance-of v1, p1, Lcom/google/android/gms/common/api/internal/s;

    if-eqz v1, :cond_0

    check-cast p1, Lcom/google/android/gms/common/api/internal/s;

    iget-object v1, p0, Lcom/google/android/gms/common/api/internal/s;->a:La3/b;

    iget-object v2, p1, Lcom/google/android/gms/common/api/internal/s;->a:La3/b;

    invoke-static {v1, v2}, Lb3/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/google/android/gms/common/api/internal/s;->b:Ly2/c;

    iget-object p1, p1, Lcom/google/android/gms/common/api/internal/s;->b:Ly2/c;

    invoke-static {v1, p1}, Lb3/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    return v0
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/s;->a:La3/b;

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object v0, v1, v2

    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/s;->b:Ly2/c;

    const/4 v2, 0x1

    aput-object v0, v1, v2

    invoke-static {v1}, Lb3/q;->b([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    invoke-static {p0}, Lb3/q;->c(Ljava/lang/Object;)Lb3/q$a;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/gms/common/api/internal/s;->a:La3/b;

    const-string v2, "key"

    invoke-virtual {v0, v2, v1}, Lb3/q$a;->a(Ljava/lang/String;Ljava/lang/Object;)Lb3/q$a;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/gms/common/api/internal/s;->b:Ly2/c;

    const-string v2, "feature"

    invoke-virtual {v0, v2, v1}, Lb3/q$a;->a(Ljava/lang/String;Ljava/lang/Object;)Lb3/q$a;

    move-result-object v0

    invoke-virtual {v0}, Lb3/q$a;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
