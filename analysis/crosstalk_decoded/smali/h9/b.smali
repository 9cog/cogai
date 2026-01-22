.class public Lh9/b;
.super Lg9/g;
.source "SourceFile"


# instance fields
.field public f0:Landroid/content/Intent;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lg9/g;-><init>()V

    return-void
.end method

.method public constructor <init>(Lg9/g;Landroid/content/Intent;)V
    .locals 0

    invoke-direct {p0}, Lg9/g;-><init>()V

    iput-object p2, p0, Lh9/b;->f0:Landroid/content/Intent;

    iget-object p2, p1, Lg9/g;->k:Ljava/lang/Integer;

    iput-object p2, p0, Lg9/g;->k:Ljava/lang/Integer;

    iget-object p2, p1, Lg9/g;->l:Ljava/lang/String;

    iput-object p2, p0, Lg9/g;->l:Ljava/lang/String;

    iget-object p2, p1, Lg9/g;->s:Ljava/lang/String;

    iput-object p2, p0, Lg9/g;->s:Ljava/lang/String;

    iget-object p2, p1, Lg9/g;->m:Ljava/lang/String;

    iput-object p2, p0, Lg9/g;->m:Ljava/lang/String;

    iget-object p2, p1, Lg9/g;->n:Ljava/lang/String;

    iput-object p2, p0, Lg9/g;->n:Ljava/lang/String;

    iget-object p2, p1, Lg9/g;->o:Ljava/lang/String;

    iput-object p2, p0, Lg9/g;->o:Ljava/lang/String;

    iget-object p2, p1, Lg9/g;->p:Ljava/lang/Boolean;

    iput-object p2, p0, Lg9/g;->p:Ljava/lang/Boolean;

    iget-object p2, p1, Lg9/g;->r:Ljava/util/Map;

    iput-object p2, p0, Lg9/g;->r:Ljava/util/Map;

    iget-object p2, p1, Lg9/g;->w:Ljava/lang/String;

    iput-object p2, p0, Lg9/g;->w:Ljava/lang/String;

    iget-object p2, p1, Lg9/g;->y:Ljava/lang/String;

    iput-object p2, p0, Lg9/g;->y:Ljava/lang/String;

    iget-object p2, p1, Lg9/g;->B:Ljava/lang/Boolean;

    iput-object p2, p0, Lg9/g;->B:Ljava/lang/Boolean;

    iget-object p2, p1, Lg9/g;->C:Ljava/lang/Boolean;

    iput-object p2, p0, Lg9/g;->C:Ljava/lang/Boolean;

    iget-object p2, p1, Lg9/g;->G:Ljava/lang/Integer;

    iput-object p2, p0, Lg9/g;->G:Ljava/lang/Integer;

    iget-object p2, p1, Lg9/g;->H:Ljava/lang/Integer;

    iput-object p2, p0, Lg9/g;->H:Ljava/lang/Integer;

    iget-object p2, p1, Lg9/g;->I:Ljava/lang/Float;

    iput-object p2, p0, Lg9/g;->I:Ljava/lang/Float;

    iget-object p2, p1, Lg9/g;->L:Ljava/lang/String;

    iput-object p2, p0, Lg9/g;->L:Ljava/lang/String;

    iget-object p2, p1, Lg9/g;->x:Ljava/lang/Boolean;

    iput-object p2, p0, Lg9/g;->x:Ljava/lang/Boolean;

    iget-object p2, p1, Lg9/g;->A:Ljava/lang/Boolean;

    iput-object p2, p0, Lg9/g;->A:Ljava/lang/Boolean;

    iget-object p2, p1, Lg9/g;->z:Ljava/lang/Boolean;

    iput-object p2, p0, Lg9/g;->z:Ljava/lang/Boolean;

    iget-object p2, p1, Lg9/g;->e0:Lme/carda/awesome_notifications/core/enumerators/h;

    iput-object p2, p0, Lg9/g;->e0:Lme/carda/awesome_notifications/core/enumerators/h;

    iget-object p2, p1, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    iput-object p2, p0, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    iget-object p2, p1, Lg9/g;->E:Ljava/lang/Boolean;

    iput-object p2, p0, Lg9/g;->E:Ljava/lang/Boolean;

    iget-object p2, p1, Lg9/g;->D:Ljava/lang/Boolean;

    iput-object p2, p0, Lg9/g;->D:Ljava/lang/Boolean;

    iget-object p2, p1, Lg9/g;->c0:Lme/carda/awesome_notifications/core/enumerators/k;

    iput-object p2, p0, Lg9/g;->c0:Lme/carda/awesome_notifications/core/enumerators/k;

    iget-object p2, p1, Lg9/g;->d0:Ljava/util/Calendar;

    iput-object p2, p0, Lg9/g;->d0:Ljava/util/Calendar;

    iget-object p2, p1, Lg9/g;->Z:Lme/carda/awesome_notifications/core/enumerators/o;

    iput-object p2, p0, Lg9/g;->Z:Lme/carda/awesome_notifications/core/enumerators/o;

    iget-object p2, p1, Lg9/g;->a0:Lme/carda/awesome_notifications/core/enumerators/k;

    iput-object p2, p0, Lg9/g;->a0:Lme/carda/awesome_notifications/core/enumerators/k;

    iget-object p1, p1, Lg9/g;->b0:Ljava/util/Calendar;

    iput-object p1, p0, Lg9/g;->b0:Ljava/util/Calendar;

    return-void
.end method


# virtual methods
.method public O()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lg9/a;->N()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public P()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    invoke-super {p0}, Lg9/g;->P()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic R(Ljava/lang/String;)Lg9/g;
    .locals 0

    invoke-virtual {p0, p1}, Lh9/b;->b0(Ljava/lang/String;)Lh9/b;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic S(Ljava/util/Map;)Lg9/g;
    .locals 0

    invoke-virtual {p0, p1}, Lh9/b;->c0(Ljava/util/Map;)Lh9/b;

    move-result-object p1

    return-object p1
.end method

.method public b0(Ljava/lang/String;)Lh9/b;
    .locals 0

    invoke-super {p0, p1}, Lg9/a;->M(Ljava/lang/String;)Lg9/a;

    move-result-object p1

    check-cast p1, Lh9/b;

    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/String;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lh9/b;->b0(Ljava/lang/String;)Lh9/b;

    move-result-object p1

    return-object p1
.end method

.method public c0(Ljava/util/Map;)Lh9/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lh9/b;"
        }
    .end annotation

    invoke-super {p0, p1}, Lg9/g;->S(Ljava/util/Map;)Lg9/g;

    move-result-object p1

    check-cast p1, Lh9/b;

    return-object p1
.end method

.method public bridge synthetic d(Ljava/util/Map;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lh9/b;->c0(Ljava/util/Map;)Lh9/b;

    move-result-object p1

    return-object p1
.end method
