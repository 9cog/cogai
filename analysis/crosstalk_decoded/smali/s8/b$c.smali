.class Ls8/b$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld9/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls8/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ls8/b;


# direct methods
.method constructor <init>(Ls8/b;)V
    .locals 0

    iput-object p1, p0, Ls8/b$c;->a:Ls8/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Ls8/b$c;->a:Ls8/b;

    invoke-static {v0}, Ls8/b;->b(Ls8/b;)Lf7/k;

    move-result-object v0

    if-eqz v0, :cond_2

    const-string v0, "silentAction"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :try_start_0
    iget-object v0, p0, Ls8/b$c;->a:Ls8/b;

    invoke-static {v0}, Ls8/b;->c(Ls8/b;)Lt8/a;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ls8/b$c;->a:Ls8/b;

    invoke-static {v0}, Ls8/b;->c(Ls8/b;)Lt8/a;

    move-result-object v0

    invoke-virtual {v0}, Lt8/a;->B()Ljava/lang/Long;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v1, "actionHandle"

    invoke-interface {p2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    iget-object v0, p0, Ls8/b$c;->a:Ls8/b;

    invoke-static {v0}, Ls8/b;->b(Ls8/b;)Lf7/k;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lf7/k;->c(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_2
    return-void
.end method
