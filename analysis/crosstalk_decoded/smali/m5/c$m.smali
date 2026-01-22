.class Lm5/c$m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm5/i;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm5/c;->b(Lr5/a;)Lm5/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lm5/i<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Lk5/f;

.field final synthetic b:Ljava/lang/reflect/Type;

.field final synthetic c:Lm5/c;


# direct methods
.method constructor <init>(Lm5/c;Lk5/f;Ljava/lang/reflect/Type;)V
    .locals 0

    iput-object p1, p0, Lm5/c$m;->c:Lm5/c;

    iput-object p2, p0, Lm5/c$m;->a:Lk5/f;

    iput-object p3, p0, Lm5/c$m;->b:Ljava/lang/reflect/Type;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    iget-object v0, p0, Lm5/c$m;->a:Lk5/f;

    iget-object v1, p0, Lm5/c$m;->b:Ljava/lang/reflect/Type;

    invoke-interface {v0, v1}, Lk5/f;->a(Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
