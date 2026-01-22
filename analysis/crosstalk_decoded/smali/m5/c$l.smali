.class Lm5/c$l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm5/i;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm5/c;->f(Ljava/lang/Class;)Lm5/i;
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
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Lm5/c;


# direct methods
.method constructor <init>(Lm5/c;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lm5/c$l;->b:Lm5/c;

    iput-object p2, p0, Lm5/c$l;->a:Ljava/lang/String;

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

    new-instance v0, Lk5/k;

    iget-object v1, p0, Lm5/c$l;->a:Ljava/lang/String;

    invoke-direct {v0, v1}, Lk5/k;-><init>(Ljava/lang/String;)V

    throw v0
.end method
