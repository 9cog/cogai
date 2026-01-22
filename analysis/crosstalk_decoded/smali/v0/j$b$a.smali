.class Lv0/j$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv0/j$b;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:Lw0/a;

.field final synthetic f:Ljava/lang/Object;

.field final synthetic g:Lv0/j$b;


# direct methods
.method constructor <init>(Lv0/j$b;Lw0/a;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lv0/j$b$a;->g:Lv0/j$b;

    iput-object p2, p0, Lv0/j$b$a;->e:Lw0/a;

    iput-object p3, p0, Lv0/j$b$a;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lv0/j$b$a;->e:Lw0/a;

    iget-object v1, p0, Lv0/j$b$a;->f:Ljava/lang/Object;

    invoke-interface {v0, v1}, Lw0/a;->accept(Ljava/lang/Object;)V

    return-void
.end method
