import { useCallback } from 'react';
import { ENTITIES, OPTIONS } from '@/constants/constants';
import { usePermissions } from '@/contexts/PermissionsContext';

const RECONCILE_ENTITIES = [ENTITIES.RELOCATION_RECONCILE, ENTITIES.RELOCATION_RECONCILE_SERVICE];

export function useCanCreateInvoice() {
  const { canCreate, canUpdate } = usePermissions();
  return (
    canCreate(ENTITIES.SUPPLIER_INVOICE) || RECONCILE_ENTITIES.some((entity) => canUpdate(entity))
  );
}

export function useCanReconcile() {
  const { hasPermission } = usePermissions();
  return useCallback(
    (storageId: number | string) =>
      RECONCILE_ENTITIES.some((entity) => hasPermission(entity, String(storageId), OPTIONS.UPDATE)),
    [hasPermission]
  );
}
