.class Lv0/a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv0/a;->a(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:Lv0/i$c;

.field final synthetic f:I

.field final synthetic g:Lv0/a;


# direct methods
.method constructor <init>(Lv0/a;Lv0/i$c;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lv0/a$b;->g:Lv0/a;

    iput-object p2, p0, Lv0/a$b;->e:Lv0/i$c;

    iput p3, p0, Lv0/a$b;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lv0/a$b;->e:Lv0/i$c;

    iget v1, p0, Lv0/a$b;->f:I

    invoke-virtual {v0, v1}, Lv0/i$c;->a(I)V

    return-void
.end method
